package com.proyecto.fitpro.controller;

import com.proyecto.fitpro.model.Cliente;
import com.proyecto.fitpro.model.Rutina;
import com.proyecto.fitpro.model.Alimentacion;
import com.proyecto.fitpro.model.Clase;
import com.proyecto.fitpro.model.Entrenador;
import com.proyecto.fitpro.service.RutinaService;
import com.proyecto.fitpro.service.AlimentacionService;
import com.proyecto.fitpro.service.ClienteService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;
import java.util.stream.Collectors;

@Controller
@RequestMapping("/cliente")
public class ClienteController {

    @Autowired
    private RutinaService rutinaService;

    @Autowired
    private AlimentacionService alimentacionService;

    @Autowired
    private ClienteService clienteService;

    @GetMapping("/panel")
    public String panel(HttpSession session, Model model) {
        String tipoUsuario = (String) session.getAttribute("tipoUsuario");
        if (!"cliente".equals(tipoUsuario)) {
            return "redirect:/login";
        }

        Cliente clienteSession = (Cliente) session.getAttribute("usuario");

        // Recargar cliente con clases desde BD
        Cliente cliente = clienteService.obtenerPorIdConClases(
                clienteSession.getIdCliente()
        ).orElse(clienteSession);

        model.addAttribute("cliente", cliente);

        // Obtener rutinas del cliente
        List<Rutina> rutinas = rutinaService.obtenerPorCliente(cliente.getIdCliente());
        model.addAttribute("rutinas", rutinas);

        // Obtener plan alimenticio del cliente
        List<Alimentacion> alimentaciones = alimentacionService.obtenerPorCliente(cliente.getIdCliente());
        model.addAttribute("alimentaciones", alimentaciones);

        // Obtener clases del cliente
        List<Clase> clases = cliente.getClases();
        model.addAttribute("clases", clases);

        // Obtener entrenadores únicos de las clases del cliente
        List<Entrenador> entrenadores = clases.stream()
                .map(Clase::getEntrenador)
                .distinct()
                .collect(Collectors.toList());
        model.addAttribute("entrenadores", entrenadores);

        return "cliente-panel";
    }

    // ========== NUEVO MÉTODO PARA ACTUALIZAR DATOS FÍSICOS ==========
    @PostMapping("/actualizar-datos-fisicos")
    public String actualizarDatosFisicos(
            @RequestParam(required = false) Double peso,
            @RequestParam(required = false) Double altura,
            @RequestParam(required = false) Integer edad,
            @RequestParam(required = false) String genero,
            @RequestParam(required = false) String objetivoFitness,
            @RequestParam(required = false) String nivelActividad,
            HttpSession session,
            RedirectAttributes redirectAttributes
    ) {
        try {
            Cliente clienteSession = (Cliente) session.getAttribute("usuario");

            // Obtener el cliente actualizado de la BD
            Cliente cliente = clienteService.obtenerPorId(clienteSession.getIdCliente())
                    .orElseThrow(() -> new RuntimeException("Cliente no encontrado"));

            // Actualizar datos físicos
            cliente.setPeso(peso);
            cliente.setAltura(altura);
            cliente.setEdad(edad);
            cliente.setGenero(genero);
            cliente.setObjetivoFitness(objetivoFitness);
            cliente.setNivelActividad(nivelActividad);

            // Guardar en BD
            clienteService.actualizar(cliente);

            // Actualizar sesión
            session.setAttribute("usuario", cliente);

            redirectAttributes.addFlashAttribute("success",
                    "✅ Datos físicos actualizados correctamente");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error",
                    "❌ Error al actualizar datos: " + e.getMessage());
        }
        return "redirect:/cliente/panel";
    }
}
