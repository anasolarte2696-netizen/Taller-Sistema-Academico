package com.uniajc.controlador;

import java.util.List;

import com.uniajc.Modelo.Docente;
import com.uniajc.servicios.DocenteService;

public class ControladorDocente {
    private DocenteService service = new DocenteService();

    
    public void crearDocente(int id, String nombre, String especialidad) throws Exception {
        Docente d = new Docente(id, nombre, especialidad);
        service.registrarDocente(d);
    }

    
    public List<Docente> obtenerDocentes() {
        return service.obtenerTodos();
    }

  public void actualizarDocente(Docente d) throws Exception {
    service.actualizarDocente(d);
}

    
    public void eliminarDocente(int id) throws Exception {
        service.eliminarDocente(id);
    }

    
    public List<Docente> buscarPorNombre(String nombre) {
        return service.buscarPorNombre(nombre);
    }
}