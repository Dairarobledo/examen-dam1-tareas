package es.fpsumma.dam1.examen.model;

import jakarta.persistence.*;
import lombok.*;
import jakarta.persistence.GenerationType;

import java.util.List;

@Data
@Entity
@AllArgsConstructor
@RequiredArgsConstructor
@Builder
@Table(name = "empleados")
public class Empleado {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long idEmpleado;
    @Column(nullable = false)
    private String nombre;
    @Column(unique = true, nullable = false)
    private String email;
    @OneToMany(mappedBy = "empleado")
    private List<Tarea> tareas;
}
