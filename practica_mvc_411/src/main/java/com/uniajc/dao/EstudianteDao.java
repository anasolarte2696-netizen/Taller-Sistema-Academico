package com.uniajc.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.SQLIntegrityConstraintViolationException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import com.uniajc.Modelo.Estudiante;
import com.uniajc.config.ConexionMySQLDatabase;

public class EstudianteDao {

    public void insertar(Estudiante estudiante) throws Exception {
        String sql = "INSERT INTO estudiante (id_estudiante, nombre, apellido, email) VALUES (?, ?, ?, ?)";
        try (Connection conn = ConexionMySQLDatabase.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, estudiante.getId_estudiante());
            ps.setString(2, estudiante.getNombre());
            ps.setString(3, estudiante.getApellido());
            ps.setString(4, estudiante.getEmail());
            ps.executeUpdate();

        } catch (SQLIntegrityConstraintViolationException e) {
            throw new Exception("El ID ya está registrado.");
        } catch (SQLException e) {
            throw new Exception("Error SQL: " + e.getMessage());
        }
    }

    public List<Estudiante> listar() {
        List<Estudiante> lista = new ArrayList<>();
        String sql = "SELECT * FROM estudiante";
        try (Connection conn = ConexionMySQLDatabase.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                lista.add(new Estudiante(
                        rs.getString("id_estudiante"),
                        rs.getString("nombre"),
                        rs.getString("apellido"),
                        rs.getString("email")
                ));
            }
        } catch (SQLException e) {
            System.out.println("Error al listar estudiantes: " + e.getMessage());
        }
        return lista;
    }

    public void actualizar(Estudiante estudiante) throws Exception {
        String sql = "UPDATE estudiante SET nombre=?, apellido=?, email=? WHERE id_estudiante=?";
        try (Connection conn = ConexionMySQLDatabase.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, estudiante.getNombre());
            ps.setString(2, estudiante.getApellido());
            ps.setString(3, estudiante.getEmail());
            ps.setString(4, estudiante.getId_estudiante());
            ps.executeUpdate();

        } catch (SQLException e) {
            throw new Exception("Error al actualizar: " + e.getMessage());
        }
    }

    public void eliminar(String id) throws Exception {
        String sql = "DELETE FROM estudiante WHERE id_estudiante=?";
        try (Connection conn = ConexionMySQLDatabase.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, id);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new Exception("Error al eliminar: " + e.getMessage());
        }
    }

    public List<Estudiante> buscarPorNombre(String nombre) {
        List<Estudiante> lista = new ArrayList<>();
        String sql = "SELECT * FROM estudiante WHERE nombre LIKE ?";
        try (Connection conn = ConexionMySQLDatabase.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, "%" + nombre + "%");
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                lista.add(new Estudiante(
                        rs.getString("id_estudiante"),
                        rs.getString("nombre"),
                        rs.getString("apellido"),
                        rs.getString("email")
                ));
            }
        } catch (SQLException e) {
            System.out.println("Error al buscar estudiantes: " + e.getMessage());
        }
        return lista;
    }
}