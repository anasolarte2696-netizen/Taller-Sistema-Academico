package com.uniajc.servicios;

import java.util.List;

import com.uniajc.Modelo.Docente;
import com.uniajc.dao.DocenteDao;

public class DocenteService {
    private DocenteDao dao = new DocenteDao();

    public void registrarDocente(Docente docente) throws Exception {
        dao.insertar(docente);
    }

    public List<Docente> obtenerTodos() {
        return dao.listar();
    }

    public void actualizarDocente(Docente docente) throws Exception {
        dao.actualizar(docente);
    }

    public void eliminarDocente(int id) throws Exception {
        dao.eliminar(id);
    }

    public List<Docente> buscarPorNombre(String nombre) {
        return dao.buscarPorNombre(nombre);
    }
}