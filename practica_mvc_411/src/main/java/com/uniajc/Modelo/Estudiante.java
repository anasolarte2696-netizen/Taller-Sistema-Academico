package com.uniajc.Modelo;

public class Estudiante {
    private String id_estudiante;
    private String nombre;
    private String apellido;
    private String email;

    public Estudiante(String id_estudiante, String nombre, String apellido, String email) {
        this.id_estudiante = id_estudiante;
        this.nombre = nombre;
        this.apellido = apellido;
        this.email = email;
    }

    
    public String getId_estudiante() { return id_estudiante; }
    public void setId_estudiante(String id_estudiante) { this.id_estudiante = id_estudiante; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getApellido() { return apellido; }
    public void setApellido(String apellido) { this.apellido = apellido; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
}


