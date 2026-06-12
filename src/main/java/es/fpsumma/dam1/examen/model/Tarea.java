package es.fpsumma.dam1.examen.model;

import es.fpsumma.dam1.examen.model.enums.Estado;
import es.fpsumma.dam1.examen.model.enums.Prioridad;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "tareas")
public class Tarea {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String descripcion;

    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private Estado estado;

    @Column(nullable = false)
    private String titulo;

    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private Prioridad prioridad;

    @Column(nullable = false)
    private LocalDate fechaLimite;

    @Column(nullable = false)
    private boolean completada;

    @ManyToOne
    @JoinColumn(name = "empleado_id")
    private Empleado empleado;
}
