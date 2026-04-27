/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.F1hub.principal.controller;

import com.F1hub.principal.model.Calendario;
import com.F1hub.principal.model.Circuito;
import com.F1hub.principal.service.ICalendarioService;
import com.F1hub.principal.service.ICircuitoService;
import jakarta.servlet.http.HttpSession;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

/**
 *
 * @author Jordy
 */
@Controller
@RequestMapping("/calendario")
public class CalendarioController {
    
    //Mostrar lista publica de calendario
    
    //Panel de admin de gestion calendario
    //CRUD de calendario
    
    @Autowired
    private ICalendarioService _calendarioService;
    
    @Autowired
    private ICircuitoService _circuitoService;
    
    @GetMapping("/lista")
    public String listarTodo(Model model, HttpSession session) {
        List<Calendario> eventos = _calendarioService.ObtenerTodos();
        model.addAttribute("eventos", eventos);
        return "calendario/listaCalendario";
    }
    
    @GetMapping("/gestion")
    public String listar(Model model, HttpSession session) {
        List<Calendario> eventos = _calendarioService.ObtenerTodos();
        model.addAttribute("eventos", eventos);
        return "calendario/gestionCalendario";
    }
    
    @GetMapping("/nuevo")
    public String verCrear(Model model, HttpSession session) {

        Calendario crearEvento = new Calendario();
        crearEvento.setCircuito(new Circuito());

        model.addAttribute("crearEvento", crearEvento);
        model.addAttribute("circuitos", _circuitoService.buscarTodos());

        return "calendario/crearEvento";
    }

    @PostMapping("/nuevo")
    public String crear(@ModelAttribute("crearEvento") Calendario crearEvento,
                        BindingResult br,
                        Model model,
                        RedirectAttributes ra,
                        HttpSession session) {

        if (crearEvento.getFechaYHora() == null) {
            br.rejectValue("fechaYHora", "required", "La fecha y hora son obligatorias.");
        }

        Integer circuitoId = (crearEvento.getCircuito() != null) ? crearEvento.getCircuito().getIdCircuito() : null;
        if (circuitoId == null) {
            br.rejectValue("circuito.idCircuito", "required", "Debes seleccionar un circuito.");
        }

        if (br.hasErrors()) {
            model.addAttribute("circuitos", _circuitoService.buscarTodos());
            return "calendario/crearEvento";
        }

        Circuito circuito = _circuitoService.buscarCircuitoPorId(circuitoId);
        if(circuito == null){
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Circuito no válido");
        }                

        crearEvento.setIdCalendario(null); 
        crearEvento.setCircuito(circuito);
        _calendarioService.Crear(crearEvento);

        ra.addFlashAttribute("msgOk", "Evento creado correctamente.");
        return "redirect:/calendario/gestion";
    }
    
    @GetMapping("/editar/{id}")
    public String verEditar(@PathVariable Integer id,
                            Model model,
                            HttpSession session) {

        Calendario evento = _calendarioService.ObtenerPorId(id);
        if(evento == null){
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Evento no encontrado");
        }

        model.addAttribute("idCalendario", id);
        model.addAttribute("editarEvento", evento);
        model.addAttribute("circuitos", _circuitoService.buscarTodos());

        return "calendario/editarEvento";
    }

    @PostMapping("/editar/{id}")
    public String editar(@PathVariable Integer id,
                         @ModelAttribute("editarEvento") Calendario editarEvento,
                         BindingResult br,
                         Model model,
                         RedirectAttributes ra,
                         HttpSession session) {

        Calendario existente = _calendarioService.ObtenerPorId(id);
        if(existente == null){
           throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Evento no encontrado");
        }

        if (editarEvento.getFechaYHora() == null) {
            br.rejectValue("fechaYHora", "required", "La fecha y hora son obligatorias.");
        }

        Integer circuitoId = (editarEvento.getCircuito() != null) ? editarEvento.getCircuito().getIdCircuito() : null;
        if (circuitoId == null) {
            br.rejectValue("circuito.idCircuito", "required", "Debes seleccionar un circuito.");
        }

        if (br.hasErrors()) {
            model.addAttribute("idCalendario", id);
            model.addAttribute("circuitos", _circuitoService.buscarTodos());
            return "calendario/editarEvento";
        }

        Circuito circuito = _circuitoService.buscarCircuitoPorId(circuitoId);
        if(circuito == null){
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Circuito no válido");
        }

        existente.setFechaYHora(editarEvento.getFechaYHora());
        existente.setCircuito(circuito);
        _calendarioService.Actualizar(existente);

        ra.addFlashAttribute("msgOk", "Evento actualizado correctamente.");
        return "redirect:/calendario/gestion";
    }
    
    @PostMapping("/eliminar/{id}")
    public String eliminar(@PathVariable Integer id,
                           RedirectAttributes ra,
                           HttpSession session) {

        Calendario calendario = _calendarioService.ObtenerPorId(id);
        if (calendario == null) {
            return "redirect:/calendario?msg=evento_no_encontrado";
        }

        _calendarioService.Eliminar(calendario);
        ra.addFlashAttribute("msgOk", "Evento eliminado.");
        return "redirect:/calendario/gestion";
    }
    
    
}
