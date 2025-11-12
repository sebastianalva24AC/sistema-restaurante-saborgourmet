package com.tecsup.restaurante.controller;

import com.tecsup.restaurante.entity.Pedido;
import com.tecsup.restaurante.service.ClienteService;
import com.tecsup.restaurante.service.MesaService;
import com.tecsup.restaurante.service.PedidoService;
import com.tecsup.restaurante.service.PlatoService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/pedidos")
@RequiredArgsConstructor
public class PedidoController {

    private final PedidoService pedidoService;
    private final MesaService mesaService;
    private final ClienteService clienteService;
    private final PlatoService platoService;

    @GetMapping
    public String listar(Model model) {
        model.addAttribute("pedidos", pedidoService.listarTodos());
        return "listar";
    }

    @GetMapping("/cocina")
    public String verCocina(Model model) {
        model.addAttribute("pedidosPendientes",
                pedidoService.listarPorEstado(Pedido.EstadoPedido.PENDIENTE));
        model.addAttribute("pedidosPreparacion",
                pedidoService.listarPorEstado(Pedido.EstadoPedido.EN_PREPARACION));
        return "pedidos/cocina";
    }

    @GetMapping("/nuevo")
    public String mostrarFormularioNuevo(Model model) {
        model.addAttribute("pedido", new Pedido());
        model.addAttribute("mesas", mesaService.listarDisponibles());
        model.addAttribute("clientes", clienteService.listarActivos());
        model.addAttribute("platos", platoService.listarActivos());
        return "pedidos/formulario";
    }

    @PostMapping("/guardar")
    public String guardar(@ModelAttribute Pedido pedido,
                          @RequestParam Long idMesa,
                          @RequestParam(required = false) Long idCliente,
                          RedirectAttributes redirectAttributes) {
        try {
            Pedido pedidoGuardado = pedidoService.registrarPedido(pedido, idMesa, idCliente);
            redirectAttributes.addFlashAttribute("mensaje", "Pedido creado exitosamente");
            redirectAttributes.addFlashAttribute("tipo", "success");
            return "redirect:/pedidos/detalle/" + pedidoGuardado.getIdPedido();
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("mensaje", "Error: " + e.getMessage());
            redirectAttributes.addFlashAttribute("tipo", "error");
            return "redirect:/pedidos/nuevo";
        }
    }

    @GetMapping("/detalle/{id}")
    public String verDetalle(@PathVariable Long id, Model model) {
        Pedido pedido = pedidoService.buscarPorId(id);
        model.addAttribute("pedido", pedido);
        model.addAttribute("platos", platoService.listarActivos());
        model.addAttribute("total", pedidoService.calcularTotal(id));
        return "pedidos/detalle";
    }

    @PostMapping("/agregar-detalle/{idPedido}")
    public String agregarDetalle(@PathVariable Long idPedido,
                                 @RequestParam Long idPlato,
                                 @RequestParam Integer cantidad,
                                 RedirectAttributes redirectAttributes) {
        try {
            pedidoService.agregarDetalle(idPedido, idPlato, cantidad);
            redirectAttributes.addFlashAttribute("mensaje", "Plato agregado al pedido");
            redirectAttributes.addFlashAttribute("tipo", "success");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("mensaje", "Error: " + e.getMessage());
            redirectAttributes.addFlashAttribute("tipo", "error");
        }
        return "redirect:/pedidos/detalle/" + idPedido;
    }

    @GetMapping("/cambiar-estado/{id}/{estado}")
    public String cambiarEstado(@PathVariable Long id,
                                @PathVariable String estado,
                                RedirectAttributes redirectAttributes) {
        try {
            Pedido.EstadoPedido nuevoEstado = Pedido.EstadoPedido.valueOf(estado);
            pedidoService.cambiarEstado(id, nuevoEstado);
            redirectAttributes.addFlashAttribute("mensaje", "Estado actualizado exitosamente");
            redirectAttributes.addFlashAttribute("tipo", "success");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("mensaje", "Error: " + e.getMessage());
            redirectAttributes.addFlashAttribute("tipo", "error");
        }
        return "redirect:/pedidos";
    }
}