package com.tecsup.restaurante.controller;

import com.tecsup.restaurante.entity.Mesa;
import com.tecsup.restaurante.service.MesaService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/mesas")
@RequiredArgsConstructor
public class MesaController {

    private final MesaService mesaService;

    @GetMapping
    public String listar(Model model) {
        model.addAttribute("mesas", mesaService.listarTodas());
        return "mesas/listar";
    }

    @GetMapping("/disponibles")
    public String listarDisponibles(Model model) {
        model.addAttribute("mesas", mesaService.listarDisponibles());
        return "mesas/disponibles";
    }

    @GetMapping("/nuevo")
    public String mostrarFormularioNuevo(Model model) {
        model.addAttribute("mesa", new Mesa());
        model.addAttribute("estados", Mesa.EstadoMesa.values());
        return "mesas/formulario";
    }

    @GetMapping("/editar/{id}")
    public String mostrarFormularioEditar(@PathVariable Long id, Model model) {
        model.addAttribute("mesa", mesaService.buscarPorId(id));
        model.addAttribute("estados", Mesa.EstadoMesa.values());
        return "mesas/formulario";
    }

    @PostMapping("/guardar")
    public String guardar(@Valid @ModelAttribute Mesa mesa,
                          BindingResult result,
                          RedirectAttributes redirectAttributes,
                          Model model) {
        if (result.hasErrors()) {
            model.addAttribute("estados", Mesa.EstadoMesa.values());
            return "mesas/formulario";
        }

        try {
            if (mesa.getIdMesa() == null) {
                mesaService.registrarMesa(mesa);
                redirectAttributes.addFlashAttribute("mensaje", "Mesa registrada exitosamente");
            } else {
                mesaService.actualizarMesa(mesa.getIdMesa(), mesa);
                redirectAttributes.addFlashAttribute("mensaje", "Mesa actualizada exitosamente");
            }
            redirectAttributes.addFlashAttribute("tipo", "success");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("mensaje", "Error: " + e.getMessage());
            redirectAttributes.addFlashAttribute("tipo", "error");
        }

        return "redirect:/mesas";
    }

    @GetMapping("/cambiar-estado/{id}/{estado}")
    public String cambiarEstado(@PathVariable Long id,
                                @PathVariable String estado,
                                RedirectAttributes redirectAttributes) {
        try {
            Mesa.EstadoMesa nuevoEstado = Mesa.EstadoMesa.valueOf(estado);
            mesaService.cambiarEstado(id, nuevoEstado);
            redirectAttributes.addFlashAttribute("mensaje", "Estado actualizado exitosamente");
            redirectAttributes.addFlashAttribute("tipo", "success");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("mensaje", "Error: " + e.getMessage());
            redirectAttributes.addFlashAttribute("tipo", "error");
        }
        return "redirect:/mesas";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminar(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        try {
            mesaService.eliminarMesa(id);
            redirectAttributes.addFlashAttribute("mensaje", "Mesa eliminada exitosamente");
            redirectAttributes.addFlashAttribute("tipo", "success");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("mensaje", "Error: " + e.getMessage());
            redirectAttributes.addFlashAttribute("tipo", "error");
        }
        return "redirect:/mesas";
    }
}