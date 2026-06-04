package es.fpsumma.dam1.examen.repository;

import es.fpsumma.dam1.examen.model.Empleado;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmpleadoRepository extends JpaRepository<Empleado,Long> {

}
