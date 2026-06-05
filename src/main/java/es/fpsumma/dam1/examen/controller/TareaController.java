package es.fpsumma.dam1.examen.controller;

import es.fpsumma.dam1.examen.model.Tarea;
import es.fpsumma.dam1.examen.service.EmpleadoService;
import es.fpsumma.dam1.examen.service.TareaService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/tareas")
public class TareaController {
    private final TareaService tareaService;
    private final EmpleadoService empleadoService;

    public TareaController(TareaService tareaService, EmpleadoService empleadoService) {
        this.tareaService = tareaService;
        this.empleadoService = empleadoService;
    }
    @GetMapping
    public String listar(Model model){
        model.addAttribute("tareas", tareaService.findAll());
        return "tareas-listado";
    }

    @GetMapping("/{id}")
    public String detalle(@PathVariable Long id, Model model){
        model.addAttribute("tarea", tareaService.findById(id));
        return "tarea-detalle";

    }

    @GetMapping("/nueva")
    public String nuevoFormulario(Model model){
        model.addAttribute("empleados",empleadoService.findAll());
        return "tarea-formulario";
    }

    @PostMapping
    public String guardar(@ModelAttribute Tarea tarea){
        tareaService.save(tarea);
        return "redirect:/tareas";
    }

    @GetMapping("/{id}/editar")
    public String editar(@PathVariable Long id, Model model){
        model.addAttribute("tarea", tareaService.findById(id));
        model.addAttribute("empleados", empleadoService.findAll());
        return "tarea-formulario";

    }

    @PostMapping("/{id}/editar")
    public String guardarTarea(@PathVariable long id, @ModelAttribute Tarea tarea){
        tareaService.save(tarea);
        return "redirect:/tareas";
    }

    @PostMapping("/{id}/eliminar")
    public String eliminar(@PathVariable Long id){
        tareaService.deletedById(id);
        return "redirect:/tareas";
    }

}
