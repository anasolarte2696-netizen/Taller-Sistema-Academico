package com.uniajc.controlador;

import java.util.List;

import com.uniajc.Modelo.Materia;
import com.uniajc.servicios.MateriaService;

public class ControladorMateria {
    private MateriaService service = new MateriaService();

    public void crearMateria(int id, String nombre, int creditos) throws Exception {
        Materia m = new Materia(id, nombre, creditos);
        service.registrarMateria(m);
    }

    public List<Materia> obtenerMaterias() {
        return service.obtenerTodas();
    }

    public void actualizarMateria(int id, String nombre, int creditos) throws Exception {
        Materia m = new Materia(id, nombre, creditos);
        service.actualizarMateria(m);
    }

    public void eliminarMateria(int id) throws Exception {
        service.eliminarMateria(id);
    }

    public List<Materia> buscarPorNombre(String nombre) {
        return service.buscarPorNombre(nombre);
    }
}
