package com.ypillaca.gestion_de_restaurante.controller;

import com.ypillaca.gestion_de_restaurante.entity.Mesa;
import com.ypillaca.gestion_de_restaurante.entity.Mesa.EstadoMesa;
import com.ypillaca.gestion_de_restaurante.service.MesaService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
@RequestMapping("/mesas")
public class MesaController {
    
    @Autowired
    private MesaService mesaService;
    
    @GetMapping
    public String listar(Model model) {
        List<Mesa> mesas = mesaService.listarTodas();
        model.addAttribute("mesas", mesas);
        return "mesas/listar";
    }
    
    @GetMapping("/nuevo")
    public String mostrarFormularioNuevo(Model model) {
        model.addAttribute("mesa", new Mesa());
        model.addAttribute("estados", EstadoMesa.values());
        return "mesas/formulario";
    }
    
    @PostMapping("/guardar")
    public String guardar(@Valid @ModelAttribute Mesa mesa, 
                         BindingResult result, 
                         RedirectAttributes redirectAttributes) {
        if (result.hasErrors()) {
            return "mesas/formulario";
        }
        
        // Validar número único
        if (mesa.getIdMesa() == null && mesaService.existePorNumero(mesa.getNumero())) {
            result.rejectValue("numero", "error.numero", "El número de mesa ya está registrado");
            return "mesas/formulario";
        }
        
        try {
            mesaService.guardar(mesa);
            redirectAttributes.addFlashAttribute("mensaje", "Mesa guardada exitosamente");
            redirectAttributes.addFlashAttribute("tipoMensaje", "success");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("mensaje", "Error al guardar mesa: " + e.getMessage());
            redirectAttributes.addFlashAttribute("tipoMensaje", "danger");
        }
        
        return "redirect:/mesas";
    }
    
    @GetMapping("/editar/{id}")
    public String mostrarFormularioEditar(@PathVariable Long id, Model model, RedirectAttributes redirectAttributes) {
        return mesaService.buscarPorId(id)
            .map(mesa -> {
                model.addAttribute("mesa", mesa);
                model.addAttribute("estados", EstadoMesa.values());
                return "mesas/formulario";
            })
            .orElseGet(() -> {
                redirectAttributes.addFlashAttribute("mensaje", "Mesa no encontrada");
                redirectAttributes.addFlashAttribute("tipoMensaje", "danger");
                return "redirect:/mesas";
            });
    }
    
    @PostMapping("/actualizar/{id}")
    public String actualizar(@PathVariable Long id, 
                            @Valid @ModelAttribute Mesa mesa, 
                            BindingResult result, 
                            Model model,
                            RedirectAttributes redirectAttributes) {
        if (result.hasErrors()) {
            model.addAttribute("estados", EstadoMesa.values());
            return "mesas/formulario";
        }
        
        try {
            mesaService.actualizar(id, mesa);
            redirectAttributes.addFlashAttribute("mensaje", "Mesa actualizada exitosamente");
            redirectAttributes.addFlashAttribute("tipoMensaje", "success");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("mensaje", "Error al actualizar mesa: " + e.getMessage());
            redirectAttributes.addFlashAttribute("tipoMensaje", "danger");
        }
        
        return "redirect:/mesas";
    }
    
    @GetMapping("/eliminar/{id}")
    public String eliminar(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        try {
            mesaService.eliminar(id);
            redirectAttributes.addFlashAttribute("mensaje", "Mesa eliminada exitosamente");
            redirectAttributes.addFlashAttribute("tipoMensaje", "success");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("mensaje", "Error al eliminar mesa: " + e.getMessage());
            redirectAttributes.addFlashAttribute("tipoMensaje", "danger");
        }
        
        return "redirect:/mesas";
    }
    
    @GetMapping("/cambiar-estado/{id}")
    public String cambiarEstado(@PathVariable Long id, 
                               @RequestParam EstadoMesa estado, 
                               RedirectAttributes redirectAttributes) {
        try {
            mesaService.cambiarEstado(id, estado);
            redirectAttributes.addFlashAttribute("mensaje", "Estado de mesa actualizado exitosamente");
            redirectAttributes.addFlashAttribute("tipoMensaje", "success");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("mensaje", "Error al cambiar estado: " + e.getMessage());
            redirectAttributes.addFlashAttribute("tipoMensaje", "danger");
        }
        
        return "redirect:/mesas";
    }
}

