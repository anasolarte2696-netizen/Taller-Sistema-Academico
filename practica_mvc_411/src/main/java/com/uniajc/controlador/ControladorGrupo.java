package com.uniajc.controlador;

import java.util.List;

import com.uniajc.Modelo.Grupo;
import com.uniajc.servicios.GrupoService;

public class ControladorGrupo {
    private GrupoService service = new GrupoService();

    public void crearGrupo(int id, int idMateria, int idDocente, String aula, String horario) throws Exception {
        Grupo g = new Grupo(id, idMateria, idDocente, aula, horario);
        service.registrarGrupo(g);
    }

    public List<Grupo> obtenerGrupos() {
        return service.obtenerTodos();
    }

    public void actualizarGrupo(int id, int idMateria, int idDocente, String aula, String horario) throws Exception {
        Grupo g = new Grupo(id, idMateria, idDocente, aula, horario);
        service.actualizarGrupo(g);
    }

    public void eliminarGrupo(int id) throws Exception {
        service.eliminarGrupo(id);
    }

    public List<Grupo> buscarPorId(int id) {
        return service.buscarPorId(id);
    }
}