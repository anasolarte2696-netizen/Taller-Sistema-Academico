package com.uniajc.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import com.uniajc.Modelo.InscripcionCurso;
import com.uniajc.config.ConexionMySQLDatabase;

public class InscripcionCursoDao {

    public void insertar(InscripcionCurso inscripcion) throws Exception {
        String sql = "INSERT INTO inscripcion_curso (id_inscripcion, id_estudiante, id_grupo, nota_final, estado) VALUES (?, ?, ?, ?, ?)";
        try (Connection conn = ConexionMySQLDatabase.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, inscripcion.getId_inscripcion());
            ps.setInt(2, inscripcion.getId_estudiante());
            ps.setInt(3, inscripcion.getId_grupo());
            ps.setFloat(4, inscripcion.getNota_final());
            ps.setString(5, inscripcion.getEstado());
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new Exception("Error al insertar inscripción: " + e.getMessage());
        }
    }

    public List<InscripcionCurso> listar() {
        List<InscripcionCurso> lista = new ArrayList<>();
        String sql = "SELECT * FROM inscripcion_curso";
        try (Connection conn = ConexionMySQLDatabase.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                lista.add(new InscripcionCurso(
                        rs.getInt("id_inscripcion"),
                        rs.getInt("id_estudiante"),
                        rs.getInt("id_grupo"),
                        rs.getFloat("nota_final"),
                        rs.getString("estado")
                ));
            }
        } catch (SQLException e) {
            System.out.println("Error al listar inscripciones: " + e.getMessage());
        }
        return lista;
    }

    public void actualizar(InscripcionCurso inscripcion) throws Exception {
        String sql = "UPDATE inscripcion_curso SET nota_final=?, estado=? WHERE id_inscripcion=?";
        try (Connection conn = ConexionMySQLDatabase.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setFloat(1, inscripcion.getNota_final());
            ps.setString(2, inscripcion.getEstado());
            ps.setInt(3, inscripcion.getId_inscripcion());
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new Exception("Error al actualizar inscripción: " + e.getMessage());
        }
    }

    public void eliminar(int id) throws Exception {
        String sql = "DELETE FROM inscripcion_curso WHERE id_inscripcion=?";
        try (Connection conn = ConexionMySQLDatabase.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new Exception("Error al eliminar inscripción: " + e.getMessage());
        }
    }

    public List<InscripcionCurso> buscarPorEstudiante(int idEstudiante) {
        List<InscripcionCurso> lista = new ArrayList<>();
        String sql = "SELECT * FROM inscripcion_curso WHERE id_estudiante = ?";
        try (Connection conn = ConexionMySQLDatabase.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, idEstudiante);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                lista.add(new InscripcionCurso(
                        rs.getInt("id_inscripcion"),
                        rs.getInt("id_estudiante"),
                        rs.getInt("id_grupo"),
                        rs.getFloat("nota_final"),
                        rs.getString("estado")
                ));
            }
        } catch (SQLException e) {
            System.out.println("Error al buscar inscripción: " + e.getMessage());
        }
        return lista;
    }
}