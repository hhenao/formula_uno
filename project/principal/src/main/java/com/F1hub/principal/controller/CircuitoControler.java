/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.F1hub.principal.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import com.F1hub.principal.service.ICircuitoService;
import com.F1hub.principal.model.Circuito;
import com.F1hub.principal.service.IUploadFileService;
import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import java.io.IOException;
import java.net.MalformedURLException;
import java.util.List;
import org.springframework.core.io.Resource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

/**
 *
 * @author Jorge Cáceres
 */
@Controller
@RequestMapping("/circuito")
public class CircuitoControler {

    @Autowired
    ICircuitoService circuitoService;
    
    @Autowired
    private IUploadFileService _uploadFileService;

    
    @GetMapping("/uploads/{filename:.+}")
    public ResponseEntity<Resource> verFoto(@PathVariable String filename) {

        Resource recurso = null;

        try {
            recurso = _uploadFileService.load(filename);
        } catch (MalformedURLException e) {
            e.printStackTrace();
        }

        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"" + recurso.getFilename() + "\"")
                .body(recurso);
    }
    
    
    @GetMapping("/lista")
    public String buscarTodos(Model model) {
        List<Circuito> listaCircuitos = circuitoService.buscarTodos();
        model.addAttribute("circuitos", listaCircuitos);
        return "circuito/listCircuitos";
    }

    @GetMapping("/gestion")
    public String gestion(Model model) {
        List<Circuito> listaCircuitos = circuitoService.buscarTodos();
        model.addAttribute("circuitos", listaCircuitos);
        return "circuito/gestionCircuitos";
    }

    @GetMapping("/nuevo")
    public String verNuevo(Model model, HttpSession session) {

        if (!model.containsAttribute("crearCircuito")) {
            model.addAttribute("crearCircuito", new Circuito());
        }
        return "circuito/crearCircuito";
    }

    @PostMapping("/nuevo")
    public String crear(@Valid @ModelAttribute("circuitoForm") Circuito form,
            BindingResult br,
            Model model,
            RedirectAttributes ra,
            HttpSession session,
            @RequestParam("file") MultipartFile imagen) {

        if (br.hasErrors()) {
            return "circuito/crearCircuito";
        }
        
        String uniqueFilename = "";
        try{
            uniqueFilename = _uploadFileService.copy(imagen);
        }catch(IOException e){
             e.printStackTrace();
        }     
        
        form.setImagen(uniqueFilename);
        form.setActivo(true);
        circuitoService.guardarCircuito(form);
        ra.addFlashAttribute("msgOk", "Circuito creado correctamente.");
        return "redirect:/circuito/gestion";
    }

    @GetMapping("/editar/{idCircuito}")
    public String verEditar(@PathVariable Integer idCircuito,
            Model model,
            HttpSession session) {

        Circuito circuito = circuitoService.buscarCircuitoPorId(idCircuito);
        if (circuito == null) {
            new ResponseStatusException(HttpStatus.NOT_FOUND, "Circuito no encontrado");
        }

        model.addAttribute("idCircuito", idCircuito);

        if (!model.containsAttribute("editarCircuito")) {
            model.addAttribute("editarCircuito", circuito);
        }
        return "circuito/editarCircuito";
    }

    @PostMapping("/editar/{idCircuito}")
    public String editar(@PathVariable Integer idCircuito,
            @Valid @ModelAttribute("circuitoForm") Circuito form,
            BindingResult br,
            Model model,
            RedirectAttributes ra,
            HttpSession session) {

        if (br.hasErrors()) {
            model.addAttribute("idCircuito", idCircuito);
            return "circuito/editarCircuito";
        }
        circuitoService.actualizarCircuito(form);
        ra.addFlashAttribute("msgOk", "Circuito actualizado correctamente.");
        return "redirect:/circuito/gestion";
    }

    @PostMapping("/eliminar/{idCircuito}")
    public String eliminar(@PathVariable Integer idCircuito,
            RedirectAttributes ra,
            HttpSession session) {

        Circuito circuito = circuitoService.buscarCircuitoPorId(idCircuito);
        if (circuito == null) {
            ra.addFlashAttribute("msgError", "Circuito no encontrado.");
            return "redirect:/circuito/gestion";
        }

        boolean valido = circuitoService.validoEliminarCircuito(idCircuito);
        if (!valido) {
            ra.addFlashAttribute("msgError", "No se puede eliminar: el circuito tiene eventos futuros en el calendario.");
            return "redirect:/circuito/gestion";
        }
        
        circuito.setActivo(false);
        circuitoService.actualizarCircuito(circuito);

        ra.addFlashAttribute("msgOk", "Circuito eliminado.");
        return "redirect:/circuito/gestion";
    }

}
