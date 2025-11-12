package com.tecsup.restaurante.aspect;

import com.tecsup.restaurante.entity.Bitacora;
import com.tecsup.restaurante.entity.Usuario;
import com.tecsup.restaurante.repository.BitacoraRepository;
import com.tecsup.restaurante.repository.UsuarioRepository;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.*;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import java.time.LocalDateTime;
import java.util.Optional;

@Aspect
@Component
@Slf4j
@RequiredArgsConstructor
public class AuditoriaAspect {

    private final BitacoraRepository bitacoraRepository;
    private final UsuarioRepository usuarioRepository;

    // Interceptar métodos save, update y delete de los servicios
    @AfterReturning(
            pointcut = "execution(* com.tecsup.restaurante.service.*Service.save*(..)) || " +
                    "execution(* com.tecsup.restaurante.service.*Service.create*(..)) || " +
                    "execution(* com.tecsup.restaurante.service.*Service.update*(..)) || " +
                    "execution(* com.tecsup.restaurante.service.*Service.delete*(..)) || " +
                    "execution(* com.tecsup.restaurante.service.*Service.registrar*(..))",
            returning = "result"
    )
    public void auditarOperacion(JoinPoint joinPoint, Object result) {
        try {
            String nombreMetodo = joinPoint.getSignature().getName();
            String clase = joinPoint.getTarget().getClass().getSimpleName();
            String tipoOperacion = determinarTipoOperacion(nombreMetodo);

            // Obtener usuario autenticado
            Authentication auth = SecurityContextHolder.getContext().getAuthentication();
            String nombreUsuario = auth != null && auth.isAuthenticated() ? auth.getName() : "SYSTEM";

            // Obtener IP del cliente
            String ipAddress = obtenerIpCliente();

            // Buscar usuario en la base de datos
            Optional<Usuario> usuarioOpt = usuarioRepository.findByNombreUsuario(nombreUsuario);

            // Crear registro de bitácora
            Bitacora bitacora = new Bitacora();
            bitacora.setAccion(String.format("%s en %s - Método: %s", tipoOperacion, clase, nombreMetodo));
            bitacora.setEntidad(extraerNombreEntidad(clase));
            bitacora.setTipoOperacion(tipoOperacion);
            bitacora.setIpAddress(ipAddress);
            bitacora.setFechaHora(LocalDateTime.now());

            // Asociar usuario si existe
            usuarioOpt.ifPresent(bitacora::setUsuario);

            bitacoraRepository.save(bitacora);

            log.info("✅ Auditoría registrada: {} - Usuario: {} - IP: {}",
                    bitacora.getAccion(), nombreUsuario, ipAddress);

        } catch (Exception e) {
            log.error("❌ Error al registrar auditoría: {}", e.getMessage());
        }
    }

    @AfterThrowing(
            pointcut = "execution(* com.tecsup.restaurante.service.*.*(..))",
            throwing = "exception"
    )
    public void auditarError(JoinPoint joinPoint, Throwable exception) {
        try {
            String nombreMetodo = joinPoint.getSignature().getName();
            String clase = joinPoint.getTarget().getClass().getSimpleName();

            Authentication auth = SecurityContextHolder.getContext().getAuthentication();
            String nombreUsuario = auth != null && auth.isAuthenticated() ? auth.getName() : "SYSTEM";

            Optional<Usuario> usuarioOpt = usuarioRepository.findByNombreUsuario(nombreUsuario);

            Bitacora bitacora = new Bitacora();
            bitacora.setAccion(String.format("ERROR en %s.%s: %s", clase, nombreMetodo, exception.getMessage()));
            bitacora.setEntidad(extraerNombreEntidad(clase));
            bitacora.setTipoOperacion("ERROR");
            bitacora.setIpAddress(obtenerIpCliente());
            bitacora.setFechaHora(LocalDateTime.now());

            usuarioOpt.ifPresent(bitacora::setUsuario);

            bitacoraRepository.save(bitacora);

            log.error("❌ Error auditado: {} - Usuario: {}", bitacora.getAccion(), nombreUsuario);

        } catch (Exception e) {
            log.error("❌ Error al registrar error en auditoría: {}", e.getMessage());
        }
    }

    private String determinarTipoOperacion(String nombreMetodo) {
        String metodo = nombreMetodo.toLowerCase();
        if (metodo.contains("save") || metodo.contains("create") || metodo.contains("registrar")) {
            return "CREATE";
        } else if (metodo.contains("update") || metodo.contains("actualizar") || metodo.contains("modificar")) {
            return "UPDATE";
        } else if (metodo.contains("delete") || metodo.contains("eliminar")) {
            return "DELETE";
        }
        return "OPERATION";
    }

    private String extraerNombreEntidad(String nombreClase) {
        return nombreClase.replace("Service", "").toUpperCase();
    }

    private String obtenerIpCliente() {
        try {
            ServletRequestAttributes attributes = (ServletRequestAttributes) RequestContextHolder.getRequestAttributes();
            if (attributes != null) {
                HttpServletRequest request = attributes.getRequest();
                String ip = request.getHeader("X-Forwarded-For");
                return (ip != null && !ip.isEmpty()) ? ip.split(",")[0] : request.getRemoteAddr();
            }
        } catch (Exception e) {
            log.warn("⚠️ No se pudo obtener IP del cliente: {}", e.getMessage());
        }
        return "UNKNOWN";
    }
}