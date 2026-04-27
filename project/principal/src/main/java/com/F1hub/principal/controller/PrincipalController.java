/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.F1hub.principal.controller;

/**
 *
 * @author Hernan Andres Henao Camelo
 */

import com.F1hub.principal.service.INoticiaService;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import com.F1hub.principal.model.Noticia;
import com.F1hub.principal.model.Votacion;
import com.F1hub.principal.service.IVotacionService;
import jakarta.servlet.http.HttpSession;
import java.time.LocalDate;
import org.springframework.ui.Model;

@Controller
public class PrincipalController {
    
    @Autowired
    private INoticiaService noticiaService;

    @Autowired
    private IVotacionService votacionService;
    
    @GetMapping("/")
    public String home(Model model, HttpSession session) { 
        
        // 1. Todas las noticias ordenadas por fecha DESC
        List<Noticia> ultimasNoticias = noticiaService.listar()
            .stream()
            .sorted((a, b) -> b.getFechaPublicacion().compareTo(a.getFechaPublicacion()))
            .toList();
        
        model.addAttribute("ultimasNoticias", ultimasNoticias);

        // 2. Noticias de HOY
        LocalDate hoy = LocalDate.now(); 
        
        List<Noticia> noticiasHoy = ultimasNoticias
            .stream()
            .filter(n -> n.getFechaPublicacion() != null 
                      && n.getFechaPublicacion().isEqual(hoy))
            .toList(); 
        
        model.addAttribute("noticiasHoy", noticiasHoy); 
        
        model.addAttribute("votacionesActivas", votacionService.ObtenerTodasVotacionesActivas()); 
        
        return "index";
    }
}
