/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.F1hub.principal.controller;

import com.F1hub.principal.Dto.CrearVotoInvitado;
import com.F1hub.principal.model.Usuario;
import com.F1hub.principal.model.VotacionIndividual;
import com.F1hub.principal.service.IVotacionIndividualService;
import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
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
@RequestMapping("/votacionIndividual")
public class VotacionIndividualController {

    @Autowired
    private IVotacionIndividualService _votacionIndividualService;
    
    
    @PostMapping("/{votacionId}/votar/{pilotoId}")
    public String votar(@PathVariable Long votacionId,
                        @PathVariable Long pilotoId,
                        HttpSession session,
                        Model model,
                        RedirectAttributes ra) {

        Usuario u = (Usuario) session.getAttribute("usuario");

        if (u == null) {
            model.addAttribute("votacionId", votacionId);
            model.addAttribute("pilotoId", pilotoId);
            model.addAttribute("crearVotoInvitado", new CrearVotoInvitado()); 
            return "votacion/votarInvitado";
        }
        
        try{
            _votacionIndividualService.CrearVotacionIndividual(u.getIdUsuario(), votacionId, pilotoId);
            ra.addFlashAttribute("msgOk", "¡Voto registrado!");
        }catch(Exception ex){
            ra.addFlashAttribute("msgError", "No se puede votar mas de una vez.");
        }    
        return "redirect:/votacion/verDetalles/" + votacionId; 
    }
    
    @PostMapping("/votarInvitado")
    public String votarInvitado(@Valid @ModelAttribute("crearVotoInvitado") CrearVotoInvitado dto,
                                BindingResult br,
                                @RequestParam Long votacionId,
                                @RequestParam Long pilotoId,
                                Model model,
                                RedirectAttributes ra) {

        if (br.hasErrors()) {
            model.addAttribute("votacionId", votacionId);
            model.addAttribute("pilotoId", pilotoId);
            return "votacion/votarInvitado";
        }

        try {
            _votacionIndividualService.registrarVotoInvitado(dto, votacionId, pilotoId);
            ra.addFlashAttribute("msgOk", "¡Voto registrado!");
            return "redirect:/votacion/verDetalles/" + votacionId;
        } catch (Exception ex) {
            model.addAttribute("votacionId", votacionId);
            model.addAttribute("pilotoId", pilotoId);
            model.addAttribute("error", ex.getMessage());
            return "votacion/votarInvitado";
        }
    }
    
    @PostMapping("/eliminar/{votacionId}")
    public String eliminarVoto(@PathVariable Long votacionId,
                              Model model,
                              RedirectAttributes ra,
                              HttpSession session){
        
        Usuario usuarioSesion = (Usuario) session.getAttribute("usuario");
        if (usuarioSesion == null) {
            ra.addFlashAttribute("msgError", "Usuario no logueado, no se puede eliminar su voto.");
            return "redirect:/votacion/verDetalles/" + votacionId;
        }
        
        VotacionIndividual votacionInd = _votacionIndividualService.ObtenerVotacionIndividualPorVotacionIdYUsuarioId(votacionId, usuarioSesion.getIdUsuario());
        
        if(votacionInd == null){
            ra.addFlashAttribute("msgError", "No puede eliminar su voto ya que aun no ha votado.");
            return "redirect:/votacion/verDetalles/" + votacionId;
        }
        
        _votacionIndividualService.eliminarVoto(votacionInd);
        ra.addFlashAttribute("msgOk", "Voto eliminado correctamente.");
        return "redirect:/votacion/verDetalles/" + votacionId;    
    }
}
