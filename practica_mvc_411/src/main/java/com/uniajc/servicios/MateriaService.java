package com.uniajc.servicios;

import java.util.List;

import com.uniajc.Modelo.Materia;
import com.uniajc.dao.MateriaDao;

public class MateriaService {
    private MateriaDao dao = new MateriaDao();

    public void registrarMateria(Materia materia) throws Exception {
        dao.insertar(materia);
    }

    public List<Materia> obtenerTodas() {
        return dao.listar();
    }

    public void actualizarMateria(Materia materia) throws Exception {
        dao.actualizar(materia);
    }

    public void eliminarMateria(int id) throws Exception {
        dao.eliminar(id);
    }

    public List<Materia> buscarPorNombre(String nombre) {
        return dao.buscarPorNombre(nombre);
    }
}