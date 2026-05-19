package com.uniajc.servicios;

import java.util.List;

import com.uniajc.Modelo.InscripcionCurso;
import com.uniajc.dao.InscripcionCursoDao;

public class InscripcionCursoService {
    private InscripcionCursoDao dao = new InscripcionCursoDao();

    public void registrarInscripcion(InscripcionCurso i) throws Exception {
        dao.insertar(i);
    }

    public void actualizarInscripcion(InscripcionCurso i) throws Exception {
        dao.actualizar(i);
    }

    public void eliminarInscripcion(int id) throws Exception {
        dao.eliminar(id);
    }

    public List<InscripcionCurso> obtenerInscripciones() {
        return dao.listar();
    }

    public List<InscripcionCurso> buscarPorEstudiante(int idEstudiante) {
        return dao.buscarPorEstudiante(idEstudiante);
    }
}