/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.F1hub.principal.controller;

import com.F1hub.principal.Dto.CrearCocheDto;
import com.F1hub.principal.Dto.CrearVotacionDto;
import com.F1hub.principal.Dto.VotacionSimpleDto;
import com.F1hub.principal.model.Votacion;
import com.F1hub.principal.service.IPilotoService;
import com.F1hub.principal.service.IVotacionIndividualService;
import com.F1hub.principal.service.IVotacionService;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

/**
 *
 * @author Jordy
 */
@Controller
@RequestMapping("/votacion")
public class VotacionController {

    @Autowired
    private IVotacionService _votacionService;

    @Autowired
    private IVotacionIndividualService _votacionIndividualService;
    
    @Autowired
    private IPilotoService _pilotoService;

    @GetMapping("/crearView")
    public String CrearView(Model model) {
        model.addAttribute("titulo", "Crear votacion.");
        CrearVotacionDto crearVotacionDto = new CrearVotacionDto();
        model.addAttribute("pilotos", _pilotoService.ObtenerTodos());
        model.addAttribute("crearVotacionDto", crearVotacionDto);
        return "votacion/crearVotacion";
    }

    @PostMapping("/registrarVotacion")
    public String RegistrarVotacion(Model model, CrearVotacionDto dto, RedirectAttributes attributes) {
        try {
            if(dto.getPilotosId().size() >= 5 && dto.getPilotosId().size() <= 10 ){
                _votacionService.CrearVotacion(dto);
                attributes.addFlashAttribute("ok", "Votacion creada correctamente");
            }else{
                attributes.addFlashAttribute("error", "No se pudo crear la votacion, no ha seleccionado entre 5 y 10 pilotos.");
            }
        } catch (Exception ex) {
            attributes.addFlashAttribute("error", "No se pudo crear la votación");
        }
        return "redirect:/votacion/listadoTodasVotaciones";
    }

    @GetMapping("/listadoTodasVotaciones")
    public String GetAllVotaciones(Model model) {
        model.addAttribute("titulo", "Listado votaciones");
        List<VotacionSimpleDto> votacionSimpleDto = _votacionService.ObtenerTodasVotaciones();
        model.addAttribute("listaVotacionSimpleDto", votacionSimpleDto);
        return "votacion/listaVotacion";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminarVotacion(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        try {
            _votacionService.DeshabilitarVotacion(id);
            redirectAttributes.addFlashAttribute("mensaje", "Votación eliminada correctamente");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "No se pudo eliminar la votación");
        }
        return "redirect:/votacion/listadoTodasVotaciones";
    }

    @GetMapping("/editar/{id}")
    public String EditarVotacion(@PathVariable Long id, Model model) {

        Votacion votacion = _votacionService.ObtenerVotacionPorId(id);
        model.addAttribute("titulo", "Editar votación");
        model.addAttribute("votacion", votacion);

        return "votacion/editarVotacion";
    }

    @PostMapping("/editar")
    public String GuardarEdicion(@ModelAttribute VotacionSimpleDto votacion,
            RedirectAttributes redirectAttributes) {

        try {
            _votacionService.ModificarVotacion(votacion);
            redirectAttributes.addFlashAttribute("mensaje", "Votación actualizada correctamente");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Error al actualizar la votación");
        }

        return "redirect:/votacion/listadoTodasVotaciones";
    }

    @GetMapping("/ver/{permalink}")
    public String DetallesPermalinkView(@PathVariable String permalink, Model model) {

        Votacion votacion = _votacionService.ObtenerVotacionPorPermalink(permalink);

        if (votacion == null) {
            return "redirect:/?msg=votacion_no_encontrada"; // o una vista 404
        }

        boolean finalizadaPorTiempo = votacion.getLimite() != null
                && java.time.LocalDateTime.now().isAfter(votacion.getLimite());

        boolean finalizada = finalizadaPorTiempo || !votacion.isActiva();

        model.addAttribute("titulo", "Votación: " + votacion.getTitulo());
        model.addAttribute("votacion", votacion);
        model.addAttribute("finalizada", finalizada);

        if (finalizada) {
            var resultados = _votacionIndividualService.contarVotosPorPiloto(votacion.getIdVotacion());
            long totalVotos = resultados.stream().mapToLong(r -> r.getVotos()).sum();

            model.addAttribute("resultados", resultados);
            model.addAttribute("totalVotos", totalVotos);
        }

        return "votacion/verDetalles";
    }

    @GetMapping("/verDetalles/{id}")
    public String DetallesView(@PathVariable Long id, Model model, RedirectAttributes ra) {

        Votacion votacion = _votacionService.ObtenerVotacionPorId(id);

        if (votacion == null) {
            ra.addFlashAttribute("msgError", "Votacion no encontrada");
            return "redirect:/votacion/listadoTodasVotaciones";
        }

        boolean finalizadaPorTiempo = votacion.getLimite() != null
                && java.time.LocalDateTime.now().isAfter(votacion.getLimite());

        boolean finalizada = finalizadaPorTiempo || !votacion.isActiva();

        model.addAttribute("titulo", "Votación: " + votacion.getTitulo());
        model.addAttribute("votacion", votacion);
        model.addAttribute("finalizada", finalizada);

        if (finalizada) {
            var resultados = _votacionIndividualService.contarVotosPorPiloto(votacion.getIdVotacion());
            long totalVotos = resultados.stream().mapToLong(r -> r.getVotos()).sum();

            model.addAttribute("resultados", resultados);
            model.addAttribute("totalVotos", totalVotos);
        }

        return "votacion/verDetalles";
    }

}
