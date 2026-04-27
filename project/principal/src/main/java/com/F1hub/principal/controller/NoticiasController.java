package com.F1hub.principal.controller;

import com.F1hub.principal.model.Noticia;
import com.F1hub.principal.service.INoticiaService;
import com.F1hub.principal.service.IUploadFileService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.Resource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.io.IOException;
import java.net.MalformedURLException;
import java.util.List;

@Controller
@RequestMapping("/noticias")
public class NoticiasController {

    @Autowired
    private INoticiaService noticiaService;

    @Autowired
    private IUploadFileService uploadFileService;

    // ✅ SERVIR IMAGENES
    @GetMapping("/uploads/{filename:.+}")
    public ResponseEntity<Resource> verImagen(@PathVariable String filename) throws MalformedURLException {
        Resource recurso = uploadFileService.load(filename);
        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"" + recurso.getFilename() + "\"")
                .body(recurso);
    }

    // ✅ LISTAR
    @GetMapping
    public String listar(Model model) {
        List<Noticia> listaNoticias = noticiaService.listar();
        model.addAttribute("listaNoticias", listaNoticias);
        return "noticias/listaNoticias";
    }

    // ✅ CREAR - FORMULARIO
    @GetMapping("/crear")
    public String verCrear(Model model) {
        model.addAttribute("noticia", new Noticia());
        return "noticias/crearNoticia";
    }

    // ✅ CREAR - GUARDAR
    @PostMapping("/crear")
    public String crear(@Valid @ModelAttribute("noticia") Noticia noticia,
                        @RequestParam("file") MultipartFile imagen,
                        RedirectAttributes ra) {

        if (!imagen.isEmpty()) {
            try {
                String nombreImagen = uploadFileService.copy(imagen);
                noticia.setImagen(nombreImagen);
            } catch (IOException e) {
                e.printStackTrace();
            }
        }

        noticiaService.guardar(noticia);
        ra.addFlashAttribute("msgOk", "Noticia creada correctamente.");
        return "redirect:/noticias";
    }

    // ✅ EDITAR - FORMULARIO
    @GetMapping("/editar/{id}")
    public String verEditar(@PathVariable Long id, Model model) {
        Noticia noticia = noticiaService.buscar(id);
        if (noticia == null) {
            return "redirect:/noticias";
        }
        model.addAttribute("noticia", noticia);
        return "noticias/editarNoticia";
    }

    // ✅ EDITAR - ACTUALIZAR
    @PostMapping("/editar/{id}")
    public String actualizar(@PathVariable Long id,
                             @Valid @ModelAttribute("noticia") Noticia noticia,
                             @RequestParam("file") MultipartFile imagen,
                             RedirectAttributes ra) {

        Noticia noticiaBD = noticiaService.buscar(id);
        if (noticiaBD == null) {
            ra.addFlashAttribute("msgError", "La noticia no existe.");
            return "redirect:/noticias";
        }

        if (!imagen.isEmpty()) {
            try {
                String nombreImagen = uploadFileService.copy(imagen);
                noticia.setImagen(nombreImagen);
            } catch (IOException e) {
                e.printStackTrace();
            }
        } else {
            noticia.setImagen(noticiaBD.getImagen());
        }

        noticia.setId(id);
        noticia.setAdmin(noticiaBD.getAdmin()); // mantener admin original

        noticiaService.guardar(noticia);
        ra.addFlashAttribute("msgOk", "Noticia actualizada correctamente.");
        return "redirect:/noticias";
    }

    // ✅ ELIMINAR
    @PostMapping("/eliminar/{id}")
    public String eliminar(@PathVariable Long id, RedirectAttributes ra) {
        Noticia noticia = noticiaService.buscar(id);
        if (noticia == null) {
            ra.addFlashAttribute("msgError", "La noticia no existe.");
            return "redirect:/noticias";
        }

        noticiaService.eliminar(id);
        ra.addFlashAttribute("msgOk", "Noticia eliminada correctamente.");
        return "redirect:/noticias";
    }
    
    
    @GetMapping("/ver/{id}")
    public String verNoticia(@PathVariable Long id, Model model) {
        Noticia noticia = noticiaService.buscar(id);
        if (noticia == null) return "redirect:/";
        model.addAttribute("noticia", noticia);
        return "noticias/verNoticia";
    }

}
