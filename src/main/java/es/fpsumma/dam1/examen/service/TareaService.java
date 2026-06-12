package es.fpsumma.dam1.examen.service;

import es.fpsumma.dam1.examen.model.Tarea;
import es.fpsumma.dam1.examen.model.enums.Estado;
import es.fpsumma.dam1.examen.repository.TareaRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TareaService {

    private final TareaRepository tareaRepository;

    public TareaService(TareaRepository tareaRepository) {
        this.tareaRepository = tareaRepository;
    }

    public List<Tarea> findAll() {
        return tareaRepository.findAll();
    }

    public Tarea findById(Long id) {
        return tareaRepository.findById(id).orElseThrow(() -> new RuntimeException("Tarea no encontrada"));
    }

    public void save(Tarea tarea) {
        tareaRepository.save(tarea);
    }

    public void deleteById(Long id){
        tareaRepository.deleteById(id);
    }

    public List<Tarea> findByEstado(Estado estado){
        return tareaRepository.findByEstado(estado);
    }

}