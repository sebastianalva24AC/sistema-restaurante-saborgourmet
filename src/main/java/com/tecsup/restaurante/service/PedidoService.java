package com.tecsup.restaurante.service;

import com.tecsup.restaurante.entity.*;
import com.tecsup.restaurante.repository.PedidoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class PedidoService {

    private final PedidoRepository pedidoRepository;
    private final MesaService mesaService;
    private final ClienteService clienteService;
    private final PlatoService platoService;

    @Transactional(readOnly = true)
    public List<Pedido> listarTodos() {
        return pedidoRepository.findAll();
    }

    @Transactional(readOnly = true)
    public List<Pedido> listarPorEstado(Pedido.EstadoPedido estado) {
        return pedidoRepository.findByEstado(estado);
    }

    @Transactional(readOnly = true)
    public Pedido buscarPorId(Long id) {
        return pedidoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Pedido no encontrado con ID: " + id));
    }

    @Transactional
    public Pedido registrarPedido(Pedido pedido, Long idMesa, Long idCliente) {
        // Buscar y asociar mesa
        Mesa mesa = mesaService.buscarPorId(idMesa);
        if (mesa.getEstado() != Mesa.EstadoMesa.DISPONIBLE) {
            throw new RuntimeException("La mesa no está disponible");
        }
        pedido.setMesa(mesa);

        // Asociar cliente si existe
        if (idCliente != null) {
            Cliente cliente = clienteService.buscarPorId(idCliente);
            pedido.setCliente(cliente);
        }

        // Establecer fecha y estado inicial
        pedido.setFechaHora(LocalDateTime.now());
        pedido.setEstado(Pedido.EstadoPedido.PENDIENTE);

        // Guardar pedido
        Pedido pedidoGuardado = pedidoRepository.save(pedido);

        // Cambiar estado de mesa a ocupada
        mesaService.cambiarEstado(idMesa, Mesa.EstadoMesa.OCUPADA);

        return pedidoGuardado;
    }

    @Transactional
    public DetallePedido agregarDetalle(Long idPedido, Long idPlato, Integer cantidad) {
        Pedido pedido = buscarPorId(idPedido);
        Plato plato = platoService.buscarPorId(idPlato);

        DetallePedido detalle = new DetallePedido();
        detalle.setPedido(pedido);
        detalle.setPlato(plato);
        detalle.setCantidad(cantidad);
        detalle.setSubtotal(plato.getPrecio().multiply(BigDecimal.valueOf(cantidad)));

        pedido.getDetalles().add(detalle);
        pedidoRepository.save(pedido);

        return detalle;
    }

    @Transactional
    public Pedido cambiarEstado(Long id, Pedido.EstadoPedido nuevoEstado) {
        Pedido pedido = buscarPorId(id);
        pedido.setEstado(nuevoEstado);

        // Si el pedido se cierra, liberar la mesa
        if (nuevoEstado == Pedido.EstadoPedido.CERRADO) {
            mesaService.cambiarEstado(pedido.getMesa().getIdMesa(), Mesa.EstadoMesa.DISPONIBLE);
        }

        return pedidoRepository.save(pedido);
    }

    @Transactional(readOnly = true)
    public BigDecimal calcularTotal(Long idPedido) {
        Pedido pedido = buscarPorId(idPedido);
        return pedido.getDetalles().stream()
                .map(DetallePedido::getSubtotal)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }
}