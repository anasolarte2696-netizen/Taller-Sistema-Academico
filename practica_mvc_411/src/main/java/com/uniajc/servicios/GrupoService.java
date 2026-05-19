package com.uniajc.servicios;

import java.util.List;

import com.uniajc.Modelo.Grupo;
import com.uniajc.dao.GrupoDao;

public class GrupoService {
    private GrupoDao dao = new GrupoDao();

    public void registrarGrupo(Grupo grupo) throws Exception {
        dao.insertar(grupo);
    }

    public List<Grupo> obtenerTodos() {
        return dao.listar();
    }

    public void actualizarGrupo(Grupo grupo) throws Exception {
        dao.actualizar(grupo);
    }

    public void eliminarGrupo(int id) throws Exception {
        dao.eliminar(id);
    }

    public List<Grupo> buscarPorId(int id) {
        return dao.buscarPorId(id);
    }
}