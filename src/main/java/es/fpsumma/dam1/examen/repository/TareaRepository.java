package es.fpsumma.dam1.examen.repository;

import es.fpsumma.dam1.examen.model.Tarea;
import es.fpsumma.dam1.examen.model.enums.Estado;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TareaRepository extends JpaRepository<Tarea, Long> {
    List<Tarea> findByEstado(Estado estado);
}
