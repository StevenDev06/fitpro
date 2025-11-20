package com.proyecto.fitpro.controller;

import jakarta.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.proyecto.fitpro.model.Cliente;
import com.proyecto.fitpro.service.AdministradorService;
import com.proyecto.fitpro.service.ClienteService;

import java.util.Optional;

import com.proyecto.fitpro.model.Medico;

@Controller
public class AuthController {

    @Autowired
    private ClienteService clienteService;

    @Autowired
    private AdministradorService administradorService;

    @GetMapping("/login")
    public String loginForm() {
        return "login";
    }

    @PostMapping("/login")
    public String login(@RequestParam String tipoUsuario,
            @RequestParam String identificador,
            @RequestParam String credential,
            HttpSession session,
            Model model) {

        if ("admin".equals(tipoUsuario)) {
            // Login como Administrador (email + teléfono)
            Optional<Medico> admin = administradorService.autenticar(identificador, credential);
            if (admin.isPresent()) {
                session.setAttribute("usuario", admin.get());
                session.setAttribute("tipoUsuario", "admin");
                return "redirect:/admin/panel";
            }
        } else {
            // Login como Cliente (documento + teléfono)
            Optional<Cliente> cliente = clienteService.autenticar(identificador, credential);
            if (cliente.isPresent()) {
                session.setAttribute("usuario", cliente.get());
                session.setAttribute("tipoUsuario", "cliente");
                return "redirect:/cliente/panel";
            }
        }

        model.addAttribute("error", "Credenciales inválidas");
        return "login";
    }

    @GetMapping("/registro")
    public String registroForm(Model model) {
        model.addAttribute("cliente", new Cliente());
        return "registro";
    }

    @PostMapping("/registro")
    public String registro(@ModelAttribute Cliente cliente, Model model) {
        try {
            clienteService.crear(cliente);
            model.addAttribute("mensaje", "Registro exitoso. Por favor inicia sesión.");
            return "login";
        } catch (Exception e) {
            model.addAttribute("error", "Error al registrar: " + e.getMessage());
            return "registro";
        }
    }

    @GetMapping("/registroAdmin")
    public String registroAdmin(Model model) {
        model.addAttribute("administrador", new Medico());
        return "registroAdmin";
    }

    @PostMapping("/registroAdmin")
    public String registro(@ModelAttribute Medico administrador, Model model) {
        try {
            administradorService.crear(administrador);
            model.addAttribute("mensaje", "Registro exitoso. Por favor inicia sesión.");
            return "login";
        } catch (Exception e) {
            model.addAttribute("error", "Error al registrar: " + e.getMessage());
            return "registroAdmin";
        }
    }

    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/";
    }
}
