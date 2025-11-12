package com.tecsup.restaurante.controller;

import com.tecsup.restaurante.entity.Plato;
import com.tecsup.restaurante.service.PlatoService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/platos")
@RequiredArgsConstructor
public class PlatoController {

    private final PlatoService platoService;

    @GetMapping
    public String listar(Model model) {
        model.addAttribute("platos", platoService.listarTodos());
        return "platos/listar";
    }

    @GetMapping("/nuevo")
    public String mostrarFormularioNuevo(Model model) {
        model.addAttribute("plato", new Plato());
        model.addAttribute("tipos", Plato.TipoPlato.values());
        return "platos/formulario";
    }

    @GetMapping("/editar/{id}")
    public String mostrarFormularioEditar(@PathVariable Long id, Model model) {
        model.addAttribute("plato", platoService.buscarPorId(id));
        model.addAttribute("tipos", Plato.TipoPlato.values());
        return "platos/formulario";
    }

    @PostMapping("/guardar")
    public String guardar(@Valid @ModelAttribute Plato plato,
                          BindingResult result,
                          RedirectAttributes redirectAttributes,
                          Model model) {
        if (result.hasErrors()) {
            model.addAttribute("tipos", Plato.TipoPlato.values());
            return "platos/formulario";
        }

        try {
            if (plato.getIdPlato() == null) {
                platoService.registrarPlato(plato);
                redirectAttributes.addFlashAttribute("mensaje", "Plato registrado exitosamente");
            } else {
                platoService.actualizarPlato(plato.getIdPlato(), plato);
                redirectAttributes.addFlashAttribute("mensaje", "Plato actualizado exitosamente");
            }
            redirectAttributes.addFlashAttribute("tipo", "success");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("mensaje", "Error: " + e.getMessage());
            redirectAttributes.addFlashAttribute("tipo", "error");
        }

        return "redirect:/platos";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminar(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        try {
            platoService.eliminarPlato(id);
            redirectAttributes.addFlashAttribute("mensaje", "Plato eliminado exitosamente");
            redirectAttributes.addFlashAttribute("tipo", "success");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("mensaje", "Error: " + e.getMessage());
            redirectAttributes.addFlashAttribute("tipo", "error");
        }
        return "redirect:/platos";
    }
}