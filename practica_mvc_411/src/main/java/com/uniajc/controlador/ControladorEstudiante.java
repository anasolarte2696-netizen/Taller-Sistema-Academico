package com.uniajc.controlador;

import java.util.List;

import com.uniajc.Modelo.Estudiante;
import com.uniajc.servicios.EstudianteService;

public class ControladorEstudiante {
    private EstudianteService service = new EstudianteService();

    public void crearEstudiante(String id, String nombre, String apellido, String email) throws Exception {
        Estudiante e = new Estudiante(id, nombre, apellido, email);
        service.registrarEstudiante(e);
    }

    public List<Estudiante> obtenerEstudiantes() {
        return service.obtenerTodos();
    }

    
    public void actualizarEstudiante(String id, String nombre, String apellido, String email) throws Exception {
        Estudiante e = new Estudiante(id, nombre, apellido, email);
        service.actualizarEstudiante(e);
    }

    
    public void eliminarEstudiante(String id) throws Exception {
        service.eliminarEstudiante(id);
    }

    
    public List<Estudiante> buscarPorNombre(String nombre) {
        return service.buscarPorNombre(nombre);
    }
}
