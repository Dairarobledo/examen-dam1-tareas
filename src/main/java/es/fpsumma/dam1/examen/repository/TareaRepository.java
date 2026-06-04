package es.fpsumma.dam1.examen.repository;

import es.fpsumma.dam1.examen.model.Tarea;
import es.fpsumma.dam1.examen.model.enumm.Estado;
import es.fpsumma.dam1.examen.model.enumm.Prioridad;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TareaRepository extends JpaRepository<Tarea,Long> {
    List<Tarea> findByEstado(Estado estado);
}
