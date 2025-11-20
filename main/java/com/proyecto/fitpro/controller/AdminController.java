package com.proyecto.fitpro.controller;

import com.proyecto.fitpro.model.*;
import com.proyecto.fitpro.service.*;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Controller
@RequestMapping("/admin")
public class AdminController {

    @Autowired
    private ClienteService clienteService;

    @Autowired
    private RutinaService rutinaService;

    @Autowired
    private AlimentacionService alimentacionService;

    @Autowired
    private EntrenadorService entrenadorService;

    @Autowired
    private ClaseService claseService;

    // ==========================================
    // PANEL PRINCIPAL
    // ==========================================
    @GetMapping("/panel")
    public String panel(HttpSession session, Model model) {
        String tipoUsuario = (String) session.getAttribute("tipoUsuario");
        if (!"admin".equals(tipoUsuario)) {
            return "redirect:/login";
        }

        // Obtener todos los datos para el panel
        List<Cliente> clientes = clienteService.obtenerTodos();
        List<Rutina> rutinas = rutinaService.obtenerTodas();
        List<Alimentacion> alimentaciones = alimentacionService.obtenerTodas();
        List<Entrenador> entrenadores = entrenadorService.obtenerTodos();
        List<Clase> clases = claseService.obtenerTodas();

        model.addAttribute("clientes", clientes);
        model.addAttribute("rutinas", rutinas);
        model.addAttribute("alimentaciones", alimentaciones);
        model.addAttribute("entrenadores", entrenadores);
        model.addAttribute("clases", clases);

        return "admin-panel";
    }

    // ==========================================
    // GESTIÓN DE CLIENTES
    // ==========================================
    @PostMapping("/cliente/crear")
    public String crearCliente(@ModelAttribute Cliente cliente, RedirectAttributes redirectAttributes) {
        try {
            clienteService.crear(cliente);
            redirectAttributes.addFlashAttribute("success", "Cliente creado exitosamente");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Error al crear cliente: " + e.getMessage());
        }
        return "redirect:/admin/panel";
    }

    @GetMapping("/cliente/editar/{id}")
    public String editarClienteForm(@PathVariable Integer id, Model model, HttpSession session) {
        String tipoUsuario = (String) session.getAttribute("tipoUsuario");
        if (!"admin".equals(tipoUsuario)) {
            return "redirect:/login";
        }

        Optional<Cliente> cliente = clienteService.obtenerPorId(id);
        if (cliente.isPresent()) {
            model.addAttribute("cliente", cliente.get());
            return "admin-cliente-editar";
        }
        return "redirect:/admin/panel";
    }

    @PostMapping("/cliente/editar/{id}")
    public String editarCliente(@PathVariable Integer id, @ModelAttribute Cliente cliente, RedirectAttributes redirectAttributes) {
        try {
            cliente.setIdCliente(id);
            clienteService.actualizar(cliente);
            redirectAttributes.addFlashAttribute("success", "Cliente actualizado exitosamente");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Error al actualizar cliente: " + e.getMessage());
        }
        return "redirect:/admin/panel";
    }

    @PostMapping("/cliente/eliminar/{id}")
    public String eliminarCliente(@PathVariable Integer id, RedirectAttributes redirectAttributes) {
        try {
            clienteService.eliminar(id);
            redirectAttributes.addFlashAttribute("success", "Cliente eliminado exitosamente");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Error al eliminar cliente: " + e.getMessage());
        }
        return "redirect:/admin/panel";
    }

    // ==========================================
    // GESTIÓN DE RUTINAS
    // ==========================================
    @PostMapping("/rutina/crear")
    public String crearRutina(@RequestParam Integer idCliente,
            @RequestParam String nombre,
            @RequestParam String objetivo,
            @RequestParam String nivel,
            RedirectAttributes redirectAttributes) {
        try {
            Optional<Cliente> clienteOpt = clienteService.obtenerPorId(idCliente);
            if (clienteOpt.isPresent()) {
                Rutina rutina = new Rutina();
                rutina.setCliente(clienteOpt.get());
                rutina.setNombre(nombre);
                rutina.setObjetivo(objetivo);
                rutina.setNivel(nivel);
                rutinaService.crear(rutina);
                redirectAttributes.addFlashAttribute("success", "Rutina creada exitosamente");
            } else {
                redirectAttributes.addFlashAttribute("error", "Cliente no encontrado");
            }
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Error al crear rutina: " + e.getMessage());
        }
        return "redirect:/admin/panel";
    }

    @GetMapping("/rutina/editar/{id}")
    public String editarRutinaForm(@PathVariable Integer id, Model model, HttpSession session) {
        String tipoUsuario = (String) session.getAttribute("tipoUsuario");
        if (!"admin".equals(tipoUsuario)) {
            return "redirect:/login";
        }

        Optional<Rutina> rutina = rutinaService.obtenerPorId(id);
        if (rutina.isPresent()) {
            model.addAttribute("rutina", rutina.get());
            model.addAttribute("clientes", clienteService.obtenerTodos());
            return "admin-rutina-editar";
        }
        return "redirect:/admin/panel";
    }

    @PostMapping("/rutina/editar/{id}")
    public String editarRutina(@PathVariable Integer id,
            @RequestParam Integer idCliente,
            @RequestParam String nombre,
            @RequestParam String objetivo,
            @RequestParam String nivel,
            RedirectAttributes redirectAttributes) {
        try {
            Optional<Rutina> rutinaOpt = rutinaService.obtenerPorId(id);
            Optional<Cliente> clienteOpt = clienteService.obtenerPorId(idCliente);

            if (rutinaOpt.isPresent() && clienteOpt.isPresent()) {
                Rutina rutina = rutinaOpt.get();
                rutina.setCliente(clienteOpt.get());
                rutina.setNombre(nombre);
                rutina.setObjetivo(objetivo);
                rutina.setNivel(nivel);
                rutinaService.actualizar(rutina);
                redirectAttributes.addFlashAttribute("success", "Rutina actualizada exitosamente");
            } else {
                redirectAttributes.addFlashAttribute("error", "Rutina o cliente no encontrados");
            }
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Error al actualizar rutina: " + e.getMessage());
        }
        return "redirect:/admin/panel";
    }

    @PostMapping("/rutina/eliminar/{id}")
    public String eliminarRutina(@PathVariable Integer id, RedirectAttributes redirectAttributes) {
        try {
            rutinaService.eliminar(id);
            redirectAttributes.addFlashAttribute("success", "Rutina eliminada exitosamente");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Error al eliminar rutina: " + e.getMessage());
        }
        return "redirect:/admin/panel";
    }

    // ==========================================
    // GESTIÓN DE ALIMENTACIÓN
    // ==========================================
    @PostMapping("/alimentacion/crear")
    public String crearAlimentacion(@RequestParam Integer idCliente,
            @RequestParam String tipoComida,
            @RequestParam Integer calorias,
            @RequestParam String descripcion,
            RedirectAttributes redirectAttributes) {
        try {
            Optional<Cliente> clienteOpt = clienteService.obtenerPorId(idCliente);
            if (clienteOpt.isPresent()) {
                Alimentacion alimentacion = new Alimentacion();
                alimentacion.setCliente(clienteOpt.get());
                alimentacion.setTipoComida(tipoComida);
                alimentacion.setCalorias(calorias);
                alimentacion.setDescripcion(descripcion);
                alimentacionService.crear(alimentacion);
                redirectAttributes.addFlashAttribute("success", "Plan alimenticio creado exitosamente");
            } else {
                redirectAttributes.addFlashAttribute("error", "Cliente no encontrado");
            }
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Error al crear plan alimenticio: " + e.getMessage());
        }
        return "redirect:/admin/panel";
    }

    @GetMapping("/alimentacion/editar/{id}")
    public String editarAlimentacionForm(@PathVariable Integer id, Model model, HttpSession session) {
        String tipoUsuario = (String) session.getAttribute("tipoUsuario");
        if (!"admin".equals(tipoUsuario)) {
            return "redirect:/login";
        }

        Optional<Alimentacion> alimentacion = alimentacionService.obtenerPorId(id);
        if (alimentacion.isPresent()) {
            model.addAttribute("alimentacion", alimentacion.get());
            model.addAttribute("clientes", clienteService.obtenerTodos());
            return "admin-alimentacion-editar";
        }
        return "redirect:/admin/panel";
    }

    @PostMapping("/alimentacion/editar/{id}")
    public String editarAlimentacion(@PathVariable Integer id,
            @RequestParam Integer idCliente,
            @RequestParam String tipoComida,
            @RequestParam Integer calorias,
            @RequestParam String descripcion,
            RedirectAttributes redirectAttributes) {
        try {
            Optional<Alimentacion> alimentacionOpt = alimentacionService.obtenerPorId(id);
            Optional<Cliente> clienteOpt = clienteService.obtenerPorId(idCliente);

            if (alimentacionOpt.isPresent() && clienteOpt.isPresent()) {
                Alimentacion alimentacion = alimentacionOpt.get();
                alimentacion.setCliente(clienteOpt.get());
                alimentacion.setTipoComida(tipoComida);
                alimentacion.setCalorias(calorias);
                alimentacion.setDescripcion(descripcion);
                alimentacionService.actualizar(alimentacion);
                redirectAttributes.addFlashAttribute("success", "Plan alimenticio actualizado exitosamente");
            } else {
                redirectAttributes.addFlashAttribute("error", "Plan o cliente no encontrados");
            }
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Error al actualizar plan: " + e.getMessage());
        }
        return "redirect:/admin/panel";
    }

    @PostMapping("/alimentacion/eliminar/{id}")
    public String eliminarAlimentacion(@PathVariable Integer id, RedirectAttributes redirectAttributes) {
        try {
            alimentacionService.eliminar(id);
            redirectAttributes.addFlashAttribute("success", "Plan alimenticio eliminado exitosamente");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Error al eliminar plan: " + e.getMessage());
        }
        return "redirect:/admin/panel";
    }

    // ==========================================
    // GESTIÓN DE ENTRENADORES
    // ==========================================
    @PostMapping("/entrenador/crear")
    public String crearEntrenador(@ModelAttribute Entrenador entrenador, RedirectAttributes redirectAttributes) {
        try {
            entrenadorService.crear(entrenador);
            redirectAttributes.addFlashAttribute("success", "Entrenador creado exitosamente");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Error al crear entrenador: " + e.getMessage());
        }
        return "redirect:/admin/panel";
    }

    @GetMapping("/entrenador/editar/{id}")
    public String editarEntrenadorForm(@PathVariable Integer id, Model model, HttpSession session) {
        String tipoUsuario = (String) session.getAttribute("tipoUsuario");
        if (!"admin".equals(tipoUsuario)) {
            return "redirect:/login";
        }

        Optional<Entrenador> entrenador = entrenadorService.obtenerPorId(id);
        if (entrenador.isPresent()) {
            model.addAttribute("entrenador", entrenador.get());
            return "admin-entrenador-editar";
        }
        return "redirect:/admin/panel";
    }

    @PostMapping("/entrenador/editar/{id}")
    public String editarEntrenador(@PathVariable Integer id, @ModelAttribute Entrenador entrenador, RedirectAttributes redirectAttributes) {
        try {
            entrenador.setIdEntrenador(id);
            entrenadorService.actualizar(entrenador);
            redirectAttributes.addFlashAttribute("success", "Entrenador actualizado exitosamente");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Error al actualizar entrenador: " + e.getMessage());
        }
        return "redirect:/admin/panel";
    }

    @PostMapping("/entrenador/eliminar/{id}")
    public String eliminarEntrenador(@PathVariable Integer id, RedirectAttributes redirectAttributes) {
        try {
            entrenadorService.eliminar(id);
            redirectAttributes.addFlashAttribute("success", "Entrenador eliminado exitosamente");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Error al eliminar entrenador: " + e.getMessage());
        }
        return "redirect:/admin/panel";
    }

    // ==========================================
    // GESTIÓN DE CLASES
    // ==========================================
    @PostMapping("/clase/crear")
    public String crearClase(@RequestParam String nombre,
            @RequestParam String descripcion,
            @RequestParam Integer capacidad,
            @RequestParam Integer idEntrenador,
            RedirectAttributes redirectAttributes) {
        try {
            Optional<Entrenador> entrenadorOpt = entrenadorService.obtenerPorId(idEntrenador);
            if (entrenadorOpt.isPresent()) {
                Clase clase = new Clase();
                clase.setNombre(nombre);
                clase.setDescripcion(descripcion);
                clase.setCapacidad(capacidad);
                clase.setEntrenador(entrenadorOpt.get());
                claseService.crear(clase);
                redirectAttributes.addFlashAttribute("success", "Clase creada exitosamente");
            } else {
                redirectAttributes.addFlashAttribute("error", "Entrenador no encontrado");
            }
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Error al crear clase: " + e.getMessage());
        }
        return "redirect:/admin/panel";
    }

    @GetMapping("/clase/editar/{id}")
    public String editarClaseForm(@PathVariable Integer id, Model model, HttpSession session) {
        String tipoUsuario = (String) session.getAttribute("tipoUsuario");
        if (!"admin".equals(tipoUsuario)) {
            return "redirect:/login";
        }

        Optional<Clase> clase = claseService.obtenerPorId(id);
        if (clase.isPresent()) {
            model.addAttribute("clase", clase.get());
            model.addAttribute("entrenadores", entrenadorService.obtenerTodos());
            return "admin-clase-editar";
        }
        return "redirect:/admin/panel";
    }

    @PostMapping("/clase/editar/{id}")
    public String editarClase(@PathVariable Integer id,
            @RequestParam String nombre,
            @RequestParam String descripcion,
            @RequestParam Integer capacidad,
            @RequestParam Integer idEntrenador,
            RedirectAttributes redirectAttributes) {
        try {
            Optional<Clase> claseOpt = claseService.obtenerPorId(id);
            Optional<Entrenador> entrenadorOpt = entrenadorService.obtenerPorId(idEntrenador);

            if (claseOpt.isPresent() && entrenadorOpt.isPresent()) {
                Clase clase = claseOpt.get();
                clase.setNombre(nombre);
                clase.setDescripcion(descripcion);
                clase.setCapacidad(capacidad);
                clase.setEntrenador(entrenadorOpt.get());
                claseService.actualizar(clase);
                redirectAttributes.addFlashAttribute("success", "Clase actualizada exitosamente");
            } else {
                redirectAttributes.addFlashAttribute("error", "Clase o entrenador no encontrados");
            }
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Error al actualizar clase: " + e.getMessage());
        }
        return "redirect:/admin/panel";
    }

    @PostMapping("/clase/eliminar/{id}")
    public String eliminarClase(@PathVariable Integer id, RedirectAttributes redirectAttributes) {
        try {
            claseService.eliminar(id);
            redirectAttributes.addFlashAttribute("success", "Clase eliminada exitosamente");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Error al eliminar clase: " + e.getMessage());
        }
        return "redirect:/admin/panel";
    }

    
    @PostMapping("/clase/inscribir")
    public String inscribirClienteEnClase(@RequestParam Integer idCliente,
            @RequestParam Integer idClase,
            RedirectAttributes redirectAttributes) {
        try {
            Optional<Cliente> clienteOpt = clienteService.obtenerPorId(idCliente);
            Optional<Clase> claseOpt = claseService.obtenerPorId(idClase);

            if (clienteOpt.isPresent() && claseOpt.isPresent()) {
                Cliente cliente = clienteOpt.get();
                Clase clase = claseOpt.get();

                if (cliente.getClases() == null) {
                    cliente.setClases(new ArrayList<>());
                }

                boolean yaInscrito = cliente.getClases().stream()
                        .anyMatch(c -> c.getIdClase().equals(idClase));

                if (yaInscrito) {
                    redirectAttributes.addFlashAttribute("error",
                            "El cliente ya está inscrito en esta clase");
                } else {
                    cliente.getClases().add(clase);
                    clienteService.actualizar(cliente);
                    redirectAttributes.addFlashAttribute("success",
                            "Cliente inscrito exitosamente en la clase");
                }
            } else {
                redirectAttributes.addFlashAttribute("error",
                        "Cliente o clase no encontrados");
            }
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error",
                    "Error al inscribir cliente: " + e.getMessage());
        }

        return "redirect:/admin/panel";
    }

    // ==========================================
// BÚSQUEDA DE CLIENTE POR DOCUMENTO
// ==========================================
    @GetMapping("/cliente/buscar")
    public String buscarClientePorDocumento(
            @RequestParam(required = false) String documento,
            HttpSession session,
            Model model) {

        String tipoUsuario = (String) session.getAttribute("tipoUsuario");
        if (!"admin".equals(tipoUsuario)) {
            return "redirect:/login";
        }

        // Obtener todos los datos para el panel
        List<Cliente> clientes = clienteService.obtenerTodos();
        List<Rutina> rutinas = rutinaService.obtenerTodas();
        List<Alimentacion> alimentaciones = alimentacionService.obtenerTodas();
        List<Entrenador> entrenadores = entrenadorService.obtenerTodos();
        List<Clase> clases = claseService.obtenerTodas();

        model.addAttribute("clientes", clientes);
        model.addAttribute("rutinas", rutinas);
        model.addAttribute("alimentaciones", alimentaciones);
        model.addAttribute("entrenadores", entrenadores);
        model.addAttribute("clases", clases);

        // Buscar cliente si se proporcionó un documento
        if (documento != null && !documento.trim().isEmpty()) {
            Optional<Cliente> clienteOpt = clienteService.obtenerPorDocumento(documento);

            if (clienteOpt.isPresent()) {
                model.addAttribute("clienteEncontrado", clienteOpt.get());
            }

            model.addAttribute("documentoBuscado", documento);
        }

        return "admin-panel";
    }
}
