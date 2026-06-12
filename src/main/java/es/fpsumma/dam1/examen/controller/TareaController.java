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
    public String listado(Model model){
        model.addAttribute("listado", tareaService.findAll());
        return "tareas-listado";
    }

    @GetMapping("/{id}")
    public String detalleTarea(@PathVariable long id, Model model){
        model.addAttribute("detalleTarea", tareaService.findById(id));
        return "tarea-detalle";
    }

    @GetMapping("/nueva")
    public String nuevaTarea(Model model){
        model.addAttribute("empleados", empleadoService.findAll() );
        return "tarea-formulario";
    }

    @PostMapping
    public String guardarTarea(@ModelAttribute Tarea tarea){
        tareaService.save(tarea);
        return "redirect:/tareas";
    }

    @GetMapping("/{id}/editar")
    public String editar(@PathVariable long id , Model model){
        model.addAttribute("editar", tareaService.findById(id));
        model.addAttribute("empleados", empleadoService.findAll());
        return "tarea-formulario";
    }

    @PostMapping("/{id}/editar")
    public String guardarEdicion(@ModelAttribute Tarea tarea, @PathVariable long id){
        tareaService.save(tarea);
        return "redirect:/tareas";
    }

    @PostMapping("/{id}/eliminar")
    public String eliminar( @PathVariable long id){
        tareaService.deleteById(id);
        return "redirect:/tareas";
    }

}
