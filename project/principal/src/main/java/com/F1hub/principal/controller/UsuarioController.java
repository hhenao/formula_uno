package com.F1hub.principal.controller;

import com.F1hub.principal.model.Usuario;
import com.F1hub.principal.service.IUsuarioService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;

@Controller
@RequestMapping("/usuario")
public class UsuarioController {

    @Autowired
    private IUsuarioService usuarioService;

    // FORM LOGIN
    @GetMapping("/login")
    public String loginForm(Model model) {
        model.addAttribute("hideMainbar", true);
        model.addAttribute("hideSearch", true);
        return "usuario/login";
    }

    @PostMapping("/login")
    public String login(
            @RequestParam String usuario,
            @RequestParam String contrasena,
            Model model,
            HttpSession session) {

        try {
            Usuario u = usuarioService.login(usuario, contrasena);
            session.setAttribute("usuario", u);
            return "redirect:/";
        } catch (Exception ex) {
            model.addAttribute("hideSearch", true);
            model.addAttribute("hideMainbar", true);
            model.addAttribute("error", ex.getMessage());
            return "usuario/login";
        }
    }

    // FORM REGISTRO
    @GetMapping("/registro")
    public String registroForm(
            @RequestParam(value = "returnTo", required = false) String returnTo,
            Model model) {
        model.addAttribute("hideMainbar", true);
        model.addAttribute("hideSearch", true);
        model.addAttribute("crearUsuario", new Usuario());
        // ✅ destino de retorno (login por defecto)
        if (returnTo == null || returnTo.isBlank() || !returnTo.startsWith("/") || returnTo.startsWith("//") || returnTo.contains("://")) {
            returnTo = "/usuario/login";
        }
        model.addAttribute("returnTo", returnTo);
        return "usuario/registro";
    }

    // LISTADO (ADMIN)
    @GetMapping("/listar")
    public String listar(
            @RequestParam(value = "returnTo", required = false) String returnTo,
            Model model) {
        model.addAttribute("usuarios", usuarioService.listarUsuariosAdmin());
        model.addAttribute("adminSimpleNav", true); // ✅ rojo solo Home
        // ✅ destino de retorno (admin por defecto)
        if (returnTo == null || returnTo.isBlank() || !returnTo.startsWith("/") || returnTo.startsWith("//") || returnTo.contains("://")) {
            returnTo = "/usuario/admin";
        }
        model.addAttribute("returnTo", returnTo);
        return "usuario/listar";
    }

    // VALIDAR
    @GetMapping("/validar/{id}")
    public String validar(@PathVariable Integer id) {
        usuarioService.validar(id);
        return "redirect:/usuario/listar";
    }

    // LOGOUT
    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/usuario/login";
    }
    
    @GetMapping("/admin")
    public String admin(Model model) {
        model.addAttribute("usuarios", usuarioService.buscarTodos());
        model.addAttribute("adminSimpleNav", true); // ✅ rojo solo Home
        return "usuario/admin";
    }
    
    @PostMapping("/registro")
    public String registrar(
            @Valid @ModelAttribute("crearUsuario") Usuario usuario,
            BindingResult result,
            @RequestParam(value = "returnTo", required = false) String returnTo,
            Model model) {

        // ✅ destino de retorno (login por defecto)
        if (returnTo == null || returnTo.isBlank() || !returnTo.startsWith("/") || returnTo.startsWith("//") || returnTo.contains("://")) {
            returnTo = "/usuario/login";
        }

        if (result.hasErrors()) {
            model.addAttribute("hideMainbar", true);
            model.addAttribute("hideSearch", true);
            model.addAttribute("returnTo", returnTo);
            return "usuario/registro";
        }

        try {
            usuarioService.registrar(usuario);
            return "redirect:" + returnTo;
        } catch (Exception ex) {
            model.addAttribute("hideMainbar", true);
            model.addAttribute("hideSearch", true);
            model.addAttribute("returnTo", returnTo);
            model.addAttribute("error", ex.getMessage());
            return "usuario/registro";
        }
    }
    
    @GetMapping("/eliminar/{id}")
    public String eliminar(@PathVariable Integer id) {
        usuarioService.eliminar(id);
        return "redirect:/usuario/listar";
    }


}

