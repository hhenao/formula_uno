/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.F1hub.principal.controller;

import com.F1hub.principal.Dto.CocheDto;
import com.F1hub.principal.Dto.CrearCocheDto;
import com.F1hub.principal.model.Coche;
import com.F1hub.principal.model.Equipo;
import com.F1hub.principal.model.Usuario;
import com.F1hub.principal.service.ICocheService;
import com.F1hub.principal.service.IEquipoService;
import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

/**
 *
 * @author Jordy
 */
@Controller
@RequestMapping("/equipos/{equipoId}/coches")
public class CocheController {

    @Autowired
    private ICocheService _cocheService;

    @Autowired
    private IEquipoService _equipoService;

    @GetMapping("/nuevo")
    public String CrearCocheForm(@PathVariable Integer equipoId, Model model) {
        Equipo equipo = _equipoService.buscarEquipoPorId(equipoId);
        model.addAttribute("equipo", equipo);

        if (!model.containsAttribute("cocheForm")) {
            model.addAttribute("cocheForm", new Coche());
        }
        return "coche/crearCoche";
    }

    @PostMapping("/nuevo")
    public String crearCoche(@PathVariable Integer equipoId,
            @Valid @ModelAttribute("cocheForm") Coche form,
            BindingResult bindingResult,
            Model model,
            HttpSession session,
            RedirectAttributes ra) {

        Equipo equipo = _equipoService.buscarEquipoPorId(equipoId);

        Usuario usuarioSesion = (Usuario) session.getAttribute("usuario");
        if (usuarioSesion == null) {
            return "redirect:/?msg=login";
        }
        
        //Se comprueba en BBDD por seguridad
        if (!_equipoService.existeMiembroEnElEquipo(equipo.getIdEquipo(), usuarioSesion.getIdUsuario())) {
            ra.addFlashAttribute("msgError", "No se ha podido el equipo, usted no pertenece a el.");
            return "redirect:/equipos/mis";
        }

        
        if (bindingResult.hasErrors()) {
            model.addAttribute("equipo", equipo);
            return "equipos/gestionCoches";
        }
        try {
            _cocheService.CrearCoche(form, equipo);

        } catch (DataIntegrityViolationException ex) {
            bindingResult.rejectValue("codigo", "duplicado", "Ese código ya existe. Usa otro.");
            model.addAttribute("equipo", equipo);
            return "equipos/gestionCoches";
        }

        ra.addFlashAttribute("msgOk", "Coche creado correctamente.");
        return "redirect:/equipos/" + equipoId + "/coches";
    }

    @GetMapping("/editar/{autoId}")
    public String verFormularioEditar(@PathVariable Integer equipoId,
            @PathVariable Long autoId,
            Model model,
            RedirectAttributes ra,
            HttpSession session) {

        Equipo equipo = _equipoService.buscarEquipoPorId(equipoId);

        Usuario usuarioSesion = (Usuario) session.getAttribute("usuario");
        if (usuarioSesion == null) {
            return "redirect:/?msg=login";
        }

        //Se comprueba en BBDD por seguridad
        if (!_equipoService.existeMiembroEnElEquipo(equipo.getIdEquipo(), usuarioSesion.getIdUsuario())) {
            ra.addFlashAttribute("msgError", "No se ha podido el equipo, usted no pertenece a el.");
            return "redirect:/equipos/mis";
        }


        Coche coche = _cocheService.ObtenerCoche(autoId);

        model.addAttribute("equipo", equipo);
        model.addAttribute("autoId", autoId);

        // Si vienes de errores, ya existirá cocheForm en el model
        if (!model.containsAttribute("cocheForm")) {
            Coche form = new Coche();
            form.setNombre(coche.getNombre());
            form.setCodigo(coche.getCodigo());
            form.setErsCurvaLenta(coche.getErsCurvaLenta());
            form.setErsCurvaMedia(coche.getErsCurvaMedia());
            form.setErsCurvaRapida(coche.getErsCurvaRapida());
            form.setConsumo(coche.getConsumo());

            model.addAttribute("cocheForm", form);
        }

        return "coche/editarCoche";
    }

    @PostMapping("/editar/{id}")
    public String Modificar(@PathVariable Integer equipoId,
            @PathVariable Long autoId,
            @Valid @ModelAttribute("cocheForm") Coche form,
            BindingResult bindingResult,
            Model model,
            RedirectAttributes ra,
            HttpSession session) {
        Equipo equipo = _equipoService.buscarEquipoPorId(equipoId);
        try {

            Usuario usuarioSesion = (Usuario) session.getAttribute("usuario");
            if (usuarioSesion == null) {
                return "redirect:/?msg=login";
            }

            //Se comprueba en BBDD por seguridad
            if (!_equipoService.existeMiembroEnElEquipo(equipo.getIdEquipo(), usuarioSesion.getIdUsuario())) {
                ra.addFlashAttribute("msgError", "No se ha podido el equipo, usted no pertenece a el.");
                return "redirect:/equipos/mis";
            }


            Coche cocheMod = new Coche();
            cocheMod.setIdAuto(form.getIdAuto());
            cocheMod.setCodigo(form.getCodigo());
            cocheMod.setConsumo(form.getConsumo());
            cocheMod.setNombre(form.getNombre());
            cocheMod.setErsCurvaLenta(form.getErsCurvaLenta());
            cocheMod.setErsCurvaMedia(form.getErsCurvaMedia());
            cocheMod.setErsCurvaRapida(form.getErsCurvaRapida());

            _cocheService.ModificarCoche(cocheMod);

        } catch (DataIntegrityViolationException ex) {
            // Código duplicado (unique)
            bindingResult.rejectValue("codigo", "duplicado", "Ese código ya existe. Usa otro.");
            model.addAttribute("equipo", equipo);
            model.addAttribute("autoId", autoId);
            return "coche/editarCoche";
        }

        ra.addFlashAttribute("msgOk", "Coche actualizado correctamente.");
        return "redirect:/equipos/" + equipoId + "/coches";
    }

    @GetMapping("/lista")
    public String listar(Model model) {
        var coches = _cocheService.ObtenerTodos();
        model.addAttribute("coches", coches);
        return "listaCoches";
    }

    @PostMapping("/eliminar/{autoId}")
    public String Eliminar(@PathVariable Integer equipoId,
            @PathVariable Long autoId,
            @Valid @ModelAttribute("cocheForm") Coche form,
            BindingResult bindingResult,
            Model model,
            RedirectAttributes ra,
            HttpSession session) {
        Equipo equipo = _equipoService.buscarEquipoPorId(equipoId);

        Usuario usuarioSesion = (Usuario) session.getAttribute("usuario");
        if (usuarioSesion == null) {
            return "redirect:/?msg=login";
        }

        //Se comprueba en BBDD por seguridad
        if (!_equipoService.existeMiembroEnElEquipo(equipo.getIdEquipo(), usuarioSesion.getIdUsuario())) {
            ra.addFlashAttribute("msgError", "No se ha podido el equipo, usted no pertenece a el.");
            return "redirect:/equipos/mis";
        }


        Coche cocheEliminar = _cocheService.ObtenerCoche(autoId);
        if (cocheEliminar != null) {
            _cocheService.EliminarCoche(cocheEliminar);
        }

        ra.addFlashAttribute("msgOk", "Coche eliminado correctamente.");
        return "redirect:/equipos/" + equipoId + "/coches";
    }

}
