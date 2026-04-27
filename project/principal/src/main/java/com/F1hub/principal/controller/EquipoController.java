package com.F1hub.principal.controller;

import com.F1hub.principal.model.Equipo;
import com.F1hub.principal.model.Piloto;
import com.F1hub.principal.model.Usuario;
import com.F1hub.principal.service.IEquipoService;
import com.F1hub.principal.service.IPilotoService;
import com.F1hub.principal.service.IUploadFileService;
import com.F1hub.principal.service.IUsuarioService;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;
import java.net.MalformedURLException;
import java.util.ArrayList;
import java.util.HashSet;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.stream.Collectors;
import org.springframework.core.io.Resource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/equipos")
public class EquipoController {

    @Autowired
    private IEquipoService equipoService;

    @Autowired
    private IUsuarioService _usuarioService;
    
    @Autowired
    private IUploadFileService _uploadFileService;
    
    @Autowired
    private IPilotoService _pilotoService;
    
    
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
    

    // ===== LISTAR TODOS LOS EQUIPOS (vista pública) =====
    @GetMapping("/listar")
    public String listarEquipos(Model model) {
        List<Equipo> lista = equipoService.buscarTodos();
        
        if(lista.isEmpty() || lista == null){
            lista = new ArrayList();
        }
        
        model.addAttribute("lista", lista);
        return "equipos/listaEquipos"; 
    }

    // ===== LISTAR EQUIPOS DEL RESPONSABLE LOGUEADO =====
    @GetMapping("/mis")
    public String misEquipos(HttpSession session, Model model) {
        
        Usuario responsable = (Usuario) session.getAttribute("usuario");
        if (responsable == null) {
            return "redirect:/?msg=login";
        }
        
        
        List<Equipo> lista = new ArrayList<>();
        
        if (responsable != null) {
            Equipo equipo = equipoService.BuscarEquipoPorMiembroResponsableId(responsable.getIdUsuario());
            if(equipo != null){
                lista.add(equipo);
            }else{
                lista = java.util.Collections.emptyList();
            }            
        }else
        {
            lista = java.util.Collections.emptyList();
        }
        
        model.addAttribute("listaEquipos", lista);
        return "equipos/misEquipos";
    }

    // ===== FORMULARIO NUEVO EQUIPO =====
    @GetMapping("/nuevo")
    public String nuevoEquipo(Model model) {
        model.addAttribute("equipo", new Equipo());
        return "equipos/formEquipo";
    }

    // ===== GUARDAR NUEVO EQUIPO =====
    @PostMapping("/guardar")
    public String guardarEquipo(@ModelAttribute("equipo") Equipo equipo,
            HttpSession session,
            Model model,
            RedirectAttributes ra,
            @RequestParam("file") MultipartFile imagen) {

        Usuario responsable = (Usuario) session.getAttribute("usuario");
        if (responsable != null) {
            equipo.setResponsablePrincipal(responsable);
            equipo.addResponsable(responsable);
        }
        
        if(equipoService.existeMiembroEnAlgunEquipo(responsable.getIdUsuario())){
            ra.addFlashAttribute("msgError", "No puede crear un nuevo equipo, usted ya pertenece a uno.");
            return "redirect:/equipos/mis";
        }
         String uniqueFilename = "";
        try{
            uniqueFilename = _uploadFileService.copy(imagen);
        }catch(IOException e){
             e.printStackTrace();
        }       
       
        equipo.setLogo(uniqueFilename);       
        equipoService.guardar(equipo);
        ra.addFlashAttribute("msgOk", "Equipo creado correctamente.");
        return "redirect:/equipos/mis";
    }

    // ===== FORMULARIO EDITAR EQUIPO =====
    @GetMapping("/editar/{idEquipo}")
    public String editarEquipo(@PathVariable("idEquipo") Integer idEquipo,
            Model model) {

        Equipo equipo = equipoService.buscarEquipoPorId(idEquipo);
        model.addAttribute("equipo", equipo);
        return "equipos/formEquipo"; // reutilizas el mismo formulario
    }

    // ===== ACTUALIZAR EQUIPO =====
    @PostMapping("/actualizar")
    public String actualizarEquipo(@ModelAttribute("equipo") Equipo equipo,
             HttpSession session,
            @RequestParam("file") MultipartFile imagen,
            RedirectAttributes ra) {
        
        if (equipo == null) {
            ra.addFlashAttribute("msgError", "Equipo no encontrado.");
            return "redirect:/equipos/mis";
        }        
        
        Usuario usuarioSesion = (Usuario) session.getAttribute("usuario");
        if (usuarioSesion == null) {
            return "redirect:/?msg=login";
        }
        
        //Se comprueba en BBDD por seguridad
        if (!equipoService.existeMiembroEnElEquipo(equipo.getIdEquipo(), usuarioSesion.getIdUsuario())) {
            ra.addFlashAttribute("msgError", "No se ha podido el equipo, usted no pertenece a el.");
            return "redirect:/equipos/mis";
        }
        
        String uniqueFilename = "";
        try{
            uniqueFilename = _uploadFileService.copy(imagen);
        }catch(IOException e){
             e.printStackTrace();
        }  
        equipo.setLogo(uniqueFilename);
        equipoService.guardar(equipo);  
        ra.addFlashAttribute("msgOk", "¡Equipo actualizado correctamente!");
        return "redirect:/equipos/mis";
    }

    // ===== ELIMINAR EQUIPO =====
    @GetMapping("/eliminar/{idEquipo}")
    public String eliminarEquipo(@PathVariable("idEquipo") Integer idEquipo,
                                 RedirectAttributes ra,
                                 HttpSession session) {

        Equipo equipo = equipoService.buscarEquipoPorId(idEquipo);
        if (equipo == null) {
            ra.addFlashAttribute("msgError", "Equipo no encontrado.");
            return "redirect:/equipos/mis";
        }        
        
        Usuario usuarioSesion = (Usuario) session.getAttribute("usuario");
        if (usuarioSesion == null) {
            return "redirect:/?msg=login";
        }
        
        //Solo el responsable principal del equipo podra eliminarlo.
        if (equipo.getResponsablePrincipal() == null
                || !Objects.equals(equipo.getResponsablePrincipal().getIdUsuario(), usuarioSesion.getIdUsuario())) {
            ra.addFlashAttribute("msgError", "Usted no es el responsable principal, no puede eliminar el equipo.");
            return "redirect:/equipos/mis";
        }
        
        if (equipo.getLogo() != null && !equipo.getLogo().isBlank()) {
            _uploadFileService.delete(equipo.getLogo());
        }

        if (equipo.getPilotos() != null && !equipo.getPilotos().isEmpty()) {
            List<Piloto> pilotos = new ArrayList<>(equipo.getPilotos());
            for (Piloto p : pilotos) {
                p.setEquipo(null);
                _pilotoService.ModificarPiloto(p); 
            }
            equipo.getPilotos().clear();
        }

        if (equipo.getResponsables() != null) {
            equipo.getResponsables().clear();
        }

        equipoService.eliminar(idEquipo);

        ra.addFlashAttribute("msgOk", "Equipo eliminado correctamente.");
        return "redirect:/equipos/mis";
    }


    @GetMapping("/buscar")
    public String buscar(@RequestParam(name = "q", required = false) String q, Model model) {
        if (q == null) {
            q = "";
        }
        model.addAttribute("listaEquipos", equipoService.buscarEquiposPorNombre(q));
        model.addAttribute("q", q);
        return "equipos/listar"; // una vista única para listar/buscar
    }

    @GetMapping("/{equipoId}/gestion")
    public String gestionEquipo(@PathVariable Integer equipoId,
            HttpSession session,
            RedirectAttributes ra,
            Model model) {

        Usuario usuarioSesion = (Usuario) session.getAttribute("usuario");
        if (usuarioSesion == null) {
            return "redirect:/?msg=login";
        }

        Equipo equipo = equipoService.buscarEquipoPorId(equipoId);
        if (equipo == null) {
            return "redirect:/equipos/mis?msg=equipo_no_encontrado";
        }

        //Se comprueba en BBDD por seguridad
        if (!equipoService.existeMiembroEnElEquipo(equipo.getIdEquipo(), usuarioSesion.getIdUsuario())) {
            ra.addFlashAttribute("msgError", "No se ha podido el equipo, usted no pertenece a el.");
            return "redirect:/equipos/mis";
        }

        Set<Usuario> miembros = (equipo.getResponsables() != null) ? equipo.getResponsables() : new HashSet<>();

        model.addAttribute("equipo", equipo);
        model.addAttribute("miembros", miembros);

        return "equipos/gestionEquipo";
    }

    

    @GetMapping("/{equipoId}/gestion/agregar")
    public String vistaAgregarMiembros(@PathVariable Integer equipoId,
                                       HttpSession session,
                                       RedirectAttributes ra,
                                       Model model) {

        Usuario usuarioSesion = (Usuario) session.getAttribute("usuario");
        if (usuarioSesion == null) return "redirect:/?msg=login";

        Equipo equipo = equipoService.buscarEquipoPorId(equipoId);
        if (equipo == null) return "redirect:/equipos/mis?msg=equipo_no_encontrado";

        //Se comprueba en BBDD por seguridad
        if (!equipoService.existeMiembroEnElEquipo(equipo.getIdEquipo(), usuarioSesion.getIdUsuario())) {
            ra.addFlashAttribute("msgError", "No se ha podido el equipo, usted no pertenece a el.");
            return "redirect:/equipos/mis";
        }

        Set<Usuario> actuales = equipo.getResponsables() != null ? equipo.getResponsables() : new HashSet<>();
        Set<Integer> idsActuales = actuales.stream().map(Usuario::getIdUsuario).collect(Collectors.toSet());

        List<Usuario> todosResponsables = _usuarioService.buscarTodosResponsablesSinEquipo();
                
        if (todosResponsables == null) todosResponsables = List.of();


        List<Usuario> disponibles = todosResponsables.stream()
                .filter(u -> !idsActuales.contains(u.getIdUsuario()) && !Objects.equals(equipo.getResponsablePrincipal().getIdUsuario(), u.getIdUsuario()) )
                .toList();

        model.addAttribute("equipo", equipo);
        model.addAttribute("disponibles", disponibles);

        return "equipos/agregarMiembros";
    }
    
    
    @PostMapping("/{equipoId}/gestion/agregar")
    public String agregarMiembros(@PathVariable Integer equipoId,
                                  @RequestParam(name = "usuarioIds", required = false) List<Integer> usuarioIds,
                                  RedirectAttributes ra,
                                  HttpSession session) {

        Usuario usuarioSesion = (Usuario) session.getAttribute("usuario");
        if (usuarioSesion == null) return "redirect:/?msg=login";

        if (usuarioIds == null || usuarioIds.isEmpty()) {
            return "redirect:/equipos/" + equipoId + "/gestion/agregar?msg=selecciona_al_menos_uno";
        }

        Equipo equipo = equipoService.buscarEquipoPorId(equipoId);
        if (equipo == null) return "redirect:/equipos/mis?msg=equipo_no_encontrado";

        //Se comprueba en BBDD por seguridad
        if (!equipoService.existeMiembroEnElEquipo(equipo.getIdEquipo(), usuarioSesion.getIdUsuario())) {
            ra.addFlashAttribute("msgError", "No se ha podido el equipo, usted no pertenece a el.");
            return "redirect:/equipos/mis";
        }

        if (equipo.getResponsables() == null) {
            equipo.setResponsables(new HashSet<>());
        }

        List<Usuario> responsablesSeleccionados = _usuarioService.obtenerUsuariosResponsablesPorIds(usuarioIds);
        
        for (Usuario u : responsablesSeleccionados) {
            equipo.addResponsable(u); 
        }

        equipoService.guardar(equipo);

        return "redirect:/equipos/" + equipoId + "/gestion?msg=miembros_agregados";
    }
    


    @PostMapping("/{equipoId}/gestion/eliminar")
    public String eliminarMiembro(@PathVariable Integer equipoId,
            @RequestParam(name = "usuarioId", required = false) Integer usuarioId,
            RedirectAttributes ra,
            HttpSession session) {

        Usuario usuarioSesion = (Usuario) session.getAttribute("usuario");
        if (usuarioSesion == null) {
            return "redirect:/?msg=login";
        }

        if (usuarioId == null) {
            return "redirect:/equipos/" + equipoId + "/gestion?msg=selecciona_miembro";
        }

        Equipo equipo = equipoService.buscarEquipoPorId(equipoId);
        if (equipo == null) {
            return "redirect:/equipos/mis?msg=equipo_no_encontrado";
        }

        //Se comprueba en BBDD por seguridad
        if (!equipoService.existeMiembroEnElEquipo(equipo.getIdEquipo(), usuarioSesion.getIdUsuario())) {
            ra.addFlashAttribute("msgError", "No se ha podido el equipo, usted no pertenece a el.");
            return "redirect:/equipos/mis";
        }

        if (equipo.getResponsablePrincipal() != null
                && Objects.equals(equipo.getResponsablePrincipal().getIdUsuario(), usuarioId)) {
            ra.addFlashAttribute("msgError", "No se ha eliminar al co-responsable, usted no es el responsable principal.");
            return "redirect:/equipos/" + equipoId + "/gestion";
        }

        if (equipo.getResponsables() != null) {
            equipo.getResponsables().removeIf(u -> Objects.equals(u.getIdUsuario(), usuarioId));
            equipoService.guardar(equipo);
        }

        return "redirect:/equipos/" + equipoId + "/gestion?msg=miembro_eliminado";
    }

    @PostMapping("/{equipoId}/gestion/hacer-principal")
    public String hacerPrincipal(@PathVariable Integer equipoId,
            @RequestParam(name = "usuarioId", required = false) Integer usuarioId,
            RedirectAttributes ra,
            HttpSession session) {

        Usuario usuarioSesion = (Usuario) session.getAttribute("usuario");
        if (usuarioSesion == null) {
            return "redirect:/?msg=login";
        }

        if (usuarioId == null) {
            return "redirect:/equipos/" + equipoId + "/gestion?msg=selecciona_miembro";
        }

        Equipo equipo = equipoService.buscarEquipoPorId(equipoId);
        if (equipo == null) {
            return "redirect:/equipos/mis?msg=equipo_no_encontrado";
        }

        //Solo el responsable principal del equipo podra asignar otro responsable principal
        if (equipo.getResponsablePrincipal() == null
                || !Objects.equals(equipo.getResponsablePrincipal().getIdUsuario(), usuarioSesion.getIdUsuario())) {
            ra.addFlashAttribute("msgError", "Usted no es el responsable principal del equipo.");
            return "redirect:/equipos/" + equipoId + "/gestion";
        }

        Usuario nuevoPrincipal = _usuarioService.buscarUsuarioPorId(usuarioId);
        if (nuevoPrincipal == null) {
            return "redirect:/equipos/" + equipoId + "/gestion?msg=usuario_no_encontrado";
        }

        if (equipo.getResponsables() == null) {
            equipo.setResponsables(new HashSet<>());
        }
        equipo.getResponsables().add(nuevoPrincipal);

        equipo.setResponsablePrincipal(nuevoPrincipal);
        equipoService.guardar(equipo);

        return "redirect:/equipos/" + equipoId + "/gestion?msg=principal_actualizado";
    }

    
    
    @GetMapping("/{equipoId}/pilotos")
    public String GestionPilotos(@PathVariable Integer equipoId,
                                       HttpSession session,
                                       RedirectAttributes ra,
                                       Model model) {
        
          Usuario usuarioSesion = (Usuario) session.getAttribute("usuario");
        if (usuarioSesion == null) {
            return "redirect:/?msg=login";
        }

        Equipo equipo = equipoService.buscarEquipoPorId(equipoId);
        if (equipo == null) {
            return "redirect:/equipos/mis?msg=equipo_no_encontrado";
        }

        //Se comprueba en BBDD por seguridad
        if (!equipoService.existeMiembroEnElEquipo(equipo.getIdEquipo(), usuarioSesion.getIdUsuario())) {
            ra.addFlashAttribute("msgError", "No se ha podido el equipo, usted no pertenece a el.");
            return "redirect:/equipos/mis";
        }
        
        model.addAttribute("equipo", equipo);
        model.addAttribute("pilotos", equipo.getPilotos());
        return "equipos/gestionPilotos"; 
    }

    
    @GetMapping("/{equipoId}/coches")
    public String GestionCoches(@PathVariable Integer equipoId,
                                       HttpSession session,
                                       RedirectAttributes ra,
                                       Model model) {
        
          Usuario usuarioSesion = (Usuario) session.getAttribute("usuario");
        if (usuarioSesion == null) {
            return "redirect:/?msg=login";
        }

        Equipo equipo = equipoService.buscarEquipoPorId(equipoId);
        if (equipo == null) {
            return "redirect:/equipos/mis?msg=equipo_no_encontrado";
        }

        //Se comprueba en BBDD por seguridad
        if (!equipoService.existeMiembroEnElEquipo(equipo.getIdEquipo(), usuarioSesion.getIdUsuario())) {
            ra.addFlashAttribute("msgError", "No se ha podido el equipo, usted no pertenece a el.");
            return "redirect:/equipos/mis";
        }
        
        model.addAttribute("equipo", equipo);
        model.addAttribute("coches", equipo.getCoches());
        return "equipos/gestionCoches";
    }
    
    @GetMapping("/pilotos")
    public String listarPilotos(HttpSession session, Model model) {

        List<Piloto> pilotos = _pilotoService.ObtenerTodos();
        model.addAttribute("pilotos", pilotos);
        return "pilotos/listaPilotos";
    }
    

}
