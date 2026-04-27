package com.F1hub.principal.controller;

import com.F1hub.principal.model.Equipo;
import com.F1hub.principal.model.Piloto;
import com.F1hub.principal.model.Usuario;
import com.F1hub.principal.service.IEquipoService;
import com.F1hub.principal.service.IPilotoService;
import com.F1hub.principal.service.IUploadFileService;
import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import java.io.IOException;
import java.net.MalformedURLException;
import java.util.Objects;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.Resource;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/equipos/{equipoId}/pilotos")
/**
 *
 * @author Zihao He
 */
public class PilotoController {
    @Autowired
    private IPilotoService _pilotoService;

    @Autowired
    private IEquipoService _equipoService;
    
    @Autowired
    private IUploadFileService _uploadFileService;
    
        
        
    @GetMapping("/nuevo")
    public String verFormularioNuevoPiloto(@PathVariable Integer equipoId,
                                           HttpSession session,
                                           RedirectAttributes ra,
                                           Model model) {

        Usuario usuarioSesion = (Usuario) session.getAttribute("usuario");
        if (usuarioSesion == null) {
            return "redirect:/?msg=login";
        }

        Equipo equipo = _equipoService.buscarEquipoPorId(equipoId);
        if (equipo == null) {
            return "redirect:/equipos/mis?msg=equipo_no_encontrado";
        }

        //Se comprueba en BBDD por seguridad
        if (!_equipoService.existeMiembroEnElEquipo(equipo.getIdEquipo(), usuarioSesion.getIdUsuario())) {
            ra.addFlashAttribute("msgError", "No se ha podido el equipo, usted no pertenece a el.");
            return "redirect:/equipos/mis";
        }

        model.addAttribute("equipo", equipo);

        if (!model.containsAttribute("pilotoForm")) {
            model.addAttribute("pilotoForm", new Piloto());
        }

        return "pilotos/crearPiloto";
    }

    @PostMapping("/nuevo")
    public String crearPiloto(@PathVariable Integer equipoId,
                              HttpSession session,
                              @Valid @ModelAttribute("pilotoForm") Piloto form,
                              BindingResult bindingResult,
                              Model model,
                              RedirectAttributes ra,
                              @RequestParam("file") MultipartFile imagen) {

        Usuario usuarioSesion = (Usuario) session.getAttribute("usuario");
        if (usuarioSesion == null) {
            return "redirect:/?msg=login";
        }

        Equipo equipo = _equipoService.buscarEquipoPorId(equipoId);
        if (equipo == null) {
            return "redirect:/equipos/mis?msg=equipo_no_encontrado";
        }

        //Se comprueba en BBDD por seguridad
        if (!_equipoService.existeMiembroEnElEquipo(equipo.getIdEquipo(), usuarioSesion.getIdUsuario())) {
            ra.addFlashAttribute("msgError", "No se ha podido el equipo, usted no pertenece a el.");
            return "redirect:/equipos/mis";
        }


        // Si hay errores, volvemos a la vista
        if (bindingResult.hasErrors()) {
            model.addAttribute("equipo", equipo);
            return "pilotos/crearPiloto";
        }
        
        if(!_pilotoService.EsNumeroDorsalValido(form.getDorsal())){
            model.addAttribute("equipo", equipo);
            return "pilotos/crearPiloto";
        }
        
        String uniqueFilename = "";
        try{
            uniqueFilename = _uploadFileService.copy(imagen);
        }catch(IOException e){
             e.printStackTrace();
        }       

        try {
            form.setFoto(uniqueFilename);
            form.setEquipo(equipo);
            form.setSiglas(form.getSiglas().toUpperCase());
            _pilotoService.CrearPiloto(form);
        } catch (DataIntegrityViolationException ex) {
            bindingResult.rejectValue("dorsal", "duplicado", "Ese dorsal ya existe. Usa otro.");
            model.addAttribute("equipo", equipo);
            return "pilotos/crearPiloto";
        }

        ra.addFlashAttribute("msgOk", "Piloto creado correctamente.");
        return "redirect:/equipos/" + equipoId + "/pilotos";
    }

    @GetMapping("/lista")
    public String listar(Model model) {
        model.addAttribute("pilotos", _pilotoService.ObtenerTodos());
        return "listaPilotos";
    }
    
    @GetMapping("/editar/{pilotoId}")
    public String verEditar(@PathVariable Integer equipoId,
                            @PathVariable Long pilotoId,
                            HttpSession session,
                            RedirectAttributes ra,
                            Model model) {

        Usuario usuarioSesion = (Usuario) session.getAttribute("usuario");
        if (usuarioSesion == null) return "redirect:/?msg=login";

        Equipo equipo = _equipoService.buscarEquipoPorId(equipoId);
        if (equipo == null) return "redirect:/equipos/mis?msg=equipo_no_encontrado";

        //Se comprueba en BBDD por seguridad
        if (!_equipoService.existeMiembroEnElEquipo(equipo.getIdEquipo(), usuarioSesion.getIdUsuario())) {
            ra.addFlashAttribute("msgError", "No se ha podido el equipo, usted no pertenece a el.");
            return "redirect:/equipos/mis";
        }

        Piloto piloto = _pilotoService.getPilotoByIdYEquipoId(equipoId, pilotoId);
        if (piloto == null) return "redirect:/equipos/" + equipoId + "/pilotos?msg=piloto_no_encontrado";

        model.addAttribute("equipo", equipo);
        model.addAttribute("pilotoId", pilotoId);

        // El HTML usa th:object="${pilotoForm}"
        if (!model.containsAttribute("pilotoForm")) {
            Piloto form = new Piloto();
            form.setNombre(piloto.getNombre());
            form.setApellidos(piloto.getApellidos());
            form.setSiglas(piloto.getSiglas());
            form.setDorsal(piloto.getDorsal());
            form.setPais(piloto.getPais());
            form.setTwitter(piloto.getTwitter());
            form.setFoto(piloto.getFoto());
            model.addAttribute("pilotoForm", form);
        }

        return "pilotos/editarPiloto";
    }

    @PostMapping("/editar/{pilotoId}")
    public String guardarEditar(@PathVariable Integer equipoId,
                            @PathVariable Long pilotoId,
                            HttpSession session,
                            @Valid @ModelAttribute("pilotoForm") Piloto form,
                            BindingResult bindingResult,
                            @RequestParam(value = "file", required = false) MultipartFile file, // ✅ NUEVO
                            Model model,
                            RedirectAttributes ra) {

        Usuario usuarioSesion = (Usuario) session.getAttribute("usuario");
        if (usuarioSesion == null) return "redirect:/?msg=login";

        Equipo equipo = _equipoService.buscarEquipoPorId(equipoId);
        if (equipo == null) return "redirect:/equipos/mis?msg=equipo_no_encontrado";

        //Se comprueba en BBDD por seguridad
        if (!_equipoService.existeMiembroEnElEquipo(equipo.getIdEquipo(), usuarioSesion.getIdUsuario())) {
            ra.addFlashAttribute("msgError", "No se ha podido el equipo, usted no pertenece a el.");
            return "redirect:/equipos/mis";
        }


        Piloto piloto = _pilotoService.getPilotoByIdYEquipoId(equipoId, pilotoId);
        if (piloto == null) return "redirect:/equipos/" + equipoId + "/pilotos?msg=piloto_no_encontrado";

        if (bindingResult.hasErrors()) {
            model.addAttribute("equipo", equipo);
            model.addAttribute("pilotoId", pilotoId);
            return "pilotos/editarPiloto";
        }

        try {
            piloto.setNombre(form.getNombre());
            piloto.setApellidos(form.getApellidos());
            piloto.setDorsal(form.getDorsal());
            piloto.setPais(form.getPais());
            piloto.setSiglas(form.getSiglas());
            piloto.setTwitter(form.getTwitter());
            String uniqueFilename = "";
            try{
                uniqueFilename = _uploadFileService.copy(file);
            }catch(IOException e){
                e.printStackTrace();
            }  
            piloto.setFoto(uniqueFilename);
            _pilotoService.ModificarPiloto(piloto);

        } catch (DataIntegrityViolationException ex) {
            bindingResult.rejectValue("dorsal", "duplicado", "Ese dorsal ya existe. Usa otro.");
            model.addAttribute("equipo", equipo);
            model.addAttribute("pilotoId", pilotoId);
            return "pilotos/editarPiloto";
        }

        ra.addFlashAttribute("msgOk", "Piloto actualizado correctamente.");
        return "redirect:/equipos/" + equipoId + "/pilotos";
    }
    
    
    @PostMapping("/quitar/{pilotoId}")
    public String quitarPilotoDelEquipo(@PathVariable Integer equipoId,
                                        @PathVariable Long pilotoId,
                                        HttpSession session,
                                        RedirectAttributes ra) {

        Usuario usuarioSesion = (Usuario) session.getAttribute("usuario");
        if (usuarioSesion == null) {
            return "redirect:/?msg=login";
        }

        Equipo equipo = _equipoService.buscarEquipoPorId(equipoId);
        if (equipo == null) {
            return "redirect:/equipos/mis?msg=equipo_no_encontrado";
        }

        //Se comprueba en BBDD por seguridad
        if (!_equipoService.existeMiembroEnElEquipo(equipo.getIdEquipo(), usuarioSesion.getIdUsuario())) {
            ra.addFlashAttribute("msgError", "No se ha podido el equipo, usted no pertenece a el.");
            return "redirect:/equipos/mis";
        }


        Piloto piloto = _pilotoService.getPilotoByIdYEquipoId(equipoId, pilotoId);
        if (piloto == null) {
            return "redirect:/equipos/" + equipoId + "/pilotos?msg=piloto_no_encontrado";
        }

        piloto.setEquipo(null);
        _pilotoService.ModificarPiloto(piloto);

        ra.addFlashAttribute("msgOk", "Piloto desvinculado del equipo.");
        return "redirect:/equipos/" + equipoId + "/pilotos";
    }

    
    
    
}
