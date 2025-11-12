package com.tecsup.restaurante.config;

import com.tecsup.restaurante.entity.*;
import com.tecsup.restaurante.repository.*;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

@Component
@RequiredArgsConstructor
@Slf4j
public class DataInitializer implements CommandLineRunner {

    private final UsuarioRepository usuarioRepository;
    private final MesaRepository mesaRepository;
    private final PlatoRepository platoRepository;
    private final ClienteRepository clienteRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) throws Exception {
        log.info("🚀 Iniciando carga de datos iniciales...");

        // Crear usuarios si no existen
        if (usuarioRepository.count() == 0) {
            crearUsuarios();
        }

        // Crear mesas si no existen
        if (mesaRepository.count() == 0) {
            crearMesas();
        }

        // Crear platos si no existen
        if (platoRepository.count() == 0) {
            crearPlatos();
        }

        // Crear clientes de prueba
        if (clienteRepository.count() == 0) {
            crearClientes();
        }

        log.info("✅ Datos iniciales cargados correctamente");
    }

    private void crearUsuarios() {
        log.info("📝 Creando usuarios...");

        Usuario admin = new Usuario();
        admin.setNombreUsuario("admin");
        admin.setContrasena(passwordEncoder.encode("admin123"));
        admin.setRol(Usuario.Rol.ADMIN);
        admin.setEstado(true);
        usuarioRepository.save(admin);

        Usuario mozo = new Usuario();
        mozo.setNombreUsuario("mozo");
        mozo.setContrasena(passwordEncoder.encode("mozo123"));
        mozo.setRol(Usuario.Rol.MOZO);
        mozo.setEstado(true);
        usuarioRepository.save(mozo);

        Usuario cocinero = new Usuario();
        cocinero.setNombreUsuario("cocinero");
        cocinero.setContrasena(passwordEncoder.encode("cocinero123"));
        cocinero.setRol(Usuario.Rol.COCINERO);
        cocinero.setEstado(true);
        usuarioRepository.save(cocinero);

        Usuario cajero = new Usuario();
        cajero.setNombreUsuario("cajero");
        cajero.setContrasena(passwordEncoder.encode("cajero123"));
        cajero.setRol(Usuario.Rol.CAJERO);
        cajero.setEstado(true);
        usuarioRepository.save(cajero);

        log.info("✅ Usuarios creados: admin, mozo, cocinero, cajero");
    }

    private void crearMesas() {
        log.info("📝 Creando mesas...");

        for (int i = 1; i <= 10; i++) {
            Mesa mesa = new Mesa();
            mesa.setNumero(i);
            mesa.setCapacidad(i % 2 == 0 ? 4 : 2);
            mesa.setEstado(Mesa.EstadoMesa.DISPONIBLE);
            mesaRepository.save(mesa);
        }

        log.info("✅ 10 mesas creadas");
    }

    private void crearPlatos() {
        log.info("📝 Creando platos...");

        // Entradas
        Plato ceviche = new Plato();
        ceviche.setNombre("Ceviche de Pescado");
        ceviche.setTipo(Plato.TipoPlato.ENTRADA);
        ceviche.setPrecio(new BigDecimal("25.00"));
        ceviche.setDescripcion("Ceviche fresco de pescado con limón y ají");
        ceviche.setEstado(true);
        platoRepository.save(ceviche);

        Plato causaLimena = new Plato();
        causaLimena.setNombre("Causa Limeña");
        causaLimena.setTipo(Plato.TipoPlato.ENTRADA);
        causaLimena.setPrecio(new BigDecimal("18.00"));
        causaLimena.setDescripcion("Causa rellena de pollo o atún");
        causaLimena.setEstado(true);
        platoRepository.save(causaLimena);

        // Fondos
        Plato lomoSaltado = new Plato();
        lomoSaltado.setNombre("Lomo Saltado");
        lomoSaltado.setTipo(Plato.TipoPlato.FONDO);
        lomoSaltado.setPrecio(new BigDecimal("35.00"));
        lomoSaltado.setDescripcion("Lomo saltado con papas y arroz");
        lomoSaltado.setEstado(true);
        platoRepository.save(lomoSaltado);

        Plato ajíGallina = new Plato();
        ajíGallina.setNombre("Ají de Gallina");
        ajíGallina.setTipo(Plato.TipoPlato.FONDO);
        ajíGallina.setPrecio(new BigDecimal("28.00"));
        ajíGallina.setDescripcion("Ají de gallina cremoso con arroz");
        ajíGallina.setEstado(true);
        platoRepository.save(ajíGallina);

        Plato arriazParrillero = new Plato();
        arriazParrillero.setNombre("Arroz Parrillero");
        arriazParrillero.setTipo(Plato.TipoPlato.FONDO);
        arriazParrillero.setPrecio(new BigDecimal("32.00"));
        arriazParrillero.setDescripcion("Arroz con carnes a la parrilla");
        arriazParrillero.setEstado(true);
        platoRepository.save(arriazParrillero);

        // Postres
        Plato suspiroLimena = new Plato();
        suspiroLimena.setNombre("Suspiro Limeño");
        suspiroLimena.setTipo(Plato.TipoPlato.POSTRE);
        suspiroLimena.setPrecio(new BigDecimal("12.00"));
        suspiroLimena.setDescripcion("Postre tradicional peruano");
        suspiroLimena.setEstado(true);
        platoRepository.save(suspiroLimena);

        Plato picarones = new Plato();
        picarones.setNombre("Picarones");
        picarones.setTipo(Plato.TipoPlato.POSTRE);
        picarones.setPrecio(new BigDecimal("10.00"));
        picarones.setDescripcion("Picarones con miel de chancaca");
        picarones.setEstado(true);
        platoRepository.save(picarones);

        // Bebidas
        Plato chichaMorada = new Plato();
        chichaMorada.setNombre("Chicha Morada");
        chichaMorada.setTipo(Plato.TipoPlato.BEBIDA);
        chichaMorada.setPrecio(new BigDecimal("5.00"));
        chichaMorada.setDescripcion("Bebida tradicional peruana");
        chichaMorada.setEstado(true);
        platoRepository.save(chichaMorada);

        Plato incaKola = new Plato();
        incaKola.setNombre("Inca Kola");
        incaKola.setTipo(Plato.TipoPlato.BEBIDA);
        incaKola.setPrecio(new BigDecimal("4.00"));
        incaKola.setDescripcion("Gaseosa peruana");
        incaKola.setEstado(true);
        platoRepository.save(incaKola);

        Plato limonada = new Plato();
        limonada.setNombre("Limonada Natural");
        limonada.setTipo(Plato.TipoPlato.BEBIDA);
        limonada.setPrecio(new BigDecimal("6.00"));
        limonada.setDescripcion("Limonada fresca natural");
        limonada.setEstado(true);
        platoRepository.save(limonada);

        log.info("✅ 10 platos creados");
    }

    private void crearClientes() {
        log.info("📝 Creando clientes de prueba...");

        Cliente cliente1 = new Cliente();
        cliente1.setDni("12345678");
        cliente1.setNombres("Juan Carlos");
        cliente1.setApellidos("Pérez García");
        cliente1.setTelefono("987654321");
        cliente1.setCorreo("juan.perez@email.com");
        cliente1.setEstado(true);
        clienteRepository.save(cliente1);

        Cliente cliente2 = new Cliente();
        cliente2.setDni("87654321");
        cliente2.setNombres("María Elena");
        cliente2.setApellidos("López Rodríguez");
        cliente2.setTelefono("976543210");
        cliente2.setCorreo("maria.lopez@email.com");
        cliente2.setEstado(true);
        clienteRepository.save(cliente2);

        Cliente cliente3 = new Cliente();
        cliente3.setDni("11223344");
        cliente3.setNombres("Carlos Alberto");
        cliente3.setApellidos("Sánchez Martínez");
        cliente3.setTelefono("965432109");
        cliente3.setCorreo("carlos.sanchez@email.com");
        cliente3.setEstado(true);
        clienteRepository.save(cliente3);

        log.info("✅ 3 clientes de prueba creados");
    }
}