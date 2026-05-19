package com.uniajc.controlador;

import java.util.List;

import com.uniajc.Modelo.InscripcionCurso;
import com.uniajc.servicios.InscripcionCursoService;

public class ControladorInscripcionCurso {
    private InscripcionCursoService service = new InscripcionCursoService();

    public void crearInscripcion(int id, int idEstudiante, int idGrupo) throws Exception {
        InscripcionCurso i = new InscripcionCurso(id, idEstudiante, idGrupo, 0.0f, "Sin nota");
        service.registrarInscripcion(i);
    }

    public void actualizarNota(int idInscripcion, float nota) throws Exception {
        InscripcionCurso i = new InscripcionCurso(idInscripcion, 0, 0, nota, (nota >= 3.0f ? "Aprobado" : "Reprobado"));
        service.actualizarInscripcion(i);
    }

    public void eliminarInscripcion(int id) throws Exception {
        service.eliminarInscripcion(id);
    }

    public List<InscripcionCurso> obtenerInscripciones() {
        return service.obtenerInscripciones();
    }

    public List<InscripcionCurso> buscarPorEstudiante(int idEstudiante) {
        return service.buscarPorEstudiante(idEstudiante);
    }
}