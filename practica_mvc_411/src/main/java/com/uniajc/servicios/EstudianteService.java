package com.uniajc.servicios;

import java.util.List;

import com.uniajc.Modelo.Estudiante;
import com.uniajc.dao.EstudianteDao;

public class EstudianteService {
    private EstudianteDao dao = new EstudianteDao();

    public void registrarEstudiante(Estudiante estudiante) throws Exception {
        dao.insertar(estudiante);
    }

    public List<Estudiante> obtenerTodos() {
        return dao.listar();
    }

    public void actualizarEstudiante(Estudiante estudiante) throws Exception {
        dao.actualizar(estudiante);
    }

    public void eliminarEstudiante(String id) throws Exception {
        dao.eliminar(id);
    }

    public List<Estudiante> buscarPorNombre(String nombre) {
        return dao.buscarPorNombre(nombre);
    }
}


