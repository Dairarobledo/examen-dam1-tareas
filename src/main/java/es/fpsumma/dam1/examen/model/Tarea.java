package es.fpsumma.dam1.examen.model;

import es.fpsumma.dam1.examen.model.enumm.Estado;
import es.fpsumma.dam1.examen.model.enumm.Prioridad;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.RequiredArgsConstructor;

import java.time.LocalDate;
@Entity
@Data
@RequiredArgsConstructor
@AllArgsConstructor
@Builder
@Table(name ="tareas")
public class Tarea {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="id")
    private Long tareaId;
    @Column(nullable = false)
    private String titulo;
    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private Estado estado;
    @Column(nullable = false)
    private String descripcion;
    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private Prioridad prioridad;
    @Column(nullable = false)
    private LocalDate fechaLimite;
    @Column(nullable = false)
    private boolean completada;
    @ManyToOne
    @JoinColumn(name ="empleado_id")
    private Empleado empleado;

}
