package com.uniajc.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.SQLIntegrityConstraintViolationException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import com.uniajc.Modelo.Docente;
import com.uniajc.config.ConexionMySQLDatabase;

public class DocenteDao {

    public void insertar(Docente docente) throws Exception {
        String sql = "INSERT INTO docente (id_docente, nombre, especialidad) VALUES (?, ?, ?)";
        try (Connection conn = ConexionMySQLDatabase.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, docente.getId_docente());
            ps.setString(2, docente.getNombre());
            ps.setString(3, docente.getEspecialidad());
            ps.executeUpdate();

        } catch (SQLIntegrityConstraintViolationException e) {
            throw new Exception("El ID ya está registrado.");
        } catch (SQLException e) {
            throw new Exception("Error SQL: " + e.getMessage());
        }
    }
    public List<Docente> listar() {
        List<Docente> lista = new ArrayList<>();
        String sql = "SELECT * FROM docente";
        try (Connection conn = ConexionMySQLDatabase.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                lista.add(new Docente(
                        rs.getInt("id_docente"),
                        rs.getString("nombre"),
                        rs.getString("especialidad")
                ));
            }
        } catch (SQLException e) {
            System.out.println("Error al listar docentes: " + e.getMessage());
        }
        return lista;
    }

    public void actualizar(Docente docente) throws Exception {
        String sql = "UPDATE docente SET nombre=?, especialidad=? WHERE id_docente=?";
        try (Connection conn = ConexionMySQLDatabase.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, docente.getNombre());
            ps.setString(2, docente.getEspecialidad());
            ps.setInt(3, docente.getId_docente());
            ps.executeUpdate();

        } catch (SQLException e) {
            throw new Exception("Error al actualizar: " + e.getMessage());
        }
    }

    public void eliminar(int id) throws Exception {
        String sql = "DELETE FROM docente WHERE id_docente=?";
        try (Connection conn = ConexionMySQLDatabase.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new Exception("Error al eliminar: " + e.getMessage());
        }
    }
    public List<Docente> buscarPorNombre(String nombre) {
        List<Docente> lista = new ArrayList<>();
        String sql = "SELECT * FROM docente WHERE nombre LIKE ?";
        try (Connection conn = ConexionMySQLDatabase.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, "%" + nombre + "%");
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                lista.add(new Docente(
                        rs.getInt("id_docente"),
                        rs.getString("nombre"),
                        rs.getString("especialidad")
                ));
            }
        } catch (SQLException e) {
            System.out.println("Error al buscar docentes: " + e.getMessage());
        }
        return lista;
    }
}