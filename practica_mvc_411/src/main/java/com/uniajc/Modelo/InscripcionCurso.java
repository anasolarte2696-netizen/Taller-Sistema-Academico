package com.uniajc.Modelo;

public class InscripcionCurso {
    private int id_inscripcion;
    private int id_estudiante;
    private int id_grupo;
    private float nota_final;
    private String estado;

    public InscripcionCurso(int id_inscripcion, int id_estudiante, int id_grupo, float nota_final, String estado) {
        this.id_inscripcion = id_inscripcion;
        this.id_estudiante = id_estudiante;
        this.id_grupo = id_grupo;
        this.nota_final = nota_final;
        this.estado = estado;
    }

    public int getId_inscripcion() { return id_inscripcion; }
    public int getId_estudiante() { return id_estudiante; }
    public int getId_grupo() { return id_grupo; }
    public float getNota_final() { return nota_final; }
    public String getEstado() { return estado; }

    public void setNota_final(float nota_final) {
        this.nota_final = nota_final;
        this.estado = (nota_final >= 3.0f) ? "Aprobado" : "Reprobado";
    }
}
