package es.fpsumma.dam1.examen.service;

import es.fpsumma.dam1.examen.model.Empleado;
import es.fpsumma.dam1.examen.repository.EmpleadoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmpleadoService{

    private final EmpleadoRepository empleadoRepository;

    public EmpleadoService(EmpleadoRepository repository) {
        this.empleadoRepository = repository;
    }

    public List<Empleado> findAll(){
        return empleadoRepository.findAll();
    }

}
