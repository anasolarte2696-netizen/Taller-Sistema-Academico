package com.uniajc.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import com.uniajc.Modelo.Materia;
import com.uniajc.config.ConexionMySQLDatabase;

public class MateriaDao {

    public void insertar(Materia materia) throws Exception {
        String sql = "INSERT INTO materia (id_materia, nombre_materia, creditos) VALUES (?, ?, ?)";
        try (Connection conn = ConexionMySQLDatabase.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, materia.getId_materia());
            ps.setString(2, materia.getNombre_materia());
            ps.setInt(3, materia.getCreditos());
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new Exception("Error al insertar materia: " + e.getMessage());
        }
    }

    public List<Materia> listar() {
        List<Materia> lista = new ArrayList<>();
        String sql = "SELECT * FROM materia";
        try (Connection conn = ConexionMySQLDatabase.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                lista.add(new Materia(
                        rs.getInt("id_materia"),
                        rs.getString("nombre_materia"),
                        rs.getInt("creditos")
                ));
            }
        } catch (SQLException e) {
            System.out.println("Error al listar materias: " + e.getMessage());
        }
        return lista;
    }

    public void actualizar(Materia materia) throws Exception {
        String sql = "UPDATE materia SET nombre_materia=?, creditos=? WHERE id_materia=?";
        try (Connection conn = ConexionMySQLDatabase.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, materia.getNombre_materia());
            ps.setInt(2, materia.getCreditos());
            ps.setInt(3, materia.getId_materia());
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new Exception("Error al actualizar materia: " + e.getMessage());
        }
    }

    public void eliminar(int id) throws Exception {
        String sql = "DELETE FROM materia WHERE id_materia=?";
        try (Connection conn = ConexionMySQLDatabase.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new Exception("Error al eliminar materia: " + e.getMessage());
        }
    }

    public List<Materia> buscarPorNombre(String nombre) {
        List<Materia> lista = new ArrayList<>();
        String sql = "SELECT * FROM materia WHERE nombre_materia LIKE ?";
        try (Connection conn = ConexionMySQLDatabase.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, "%" + nombre + "%");
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                lista.add(new Materia(
                        rs.getInt("id_materia"),
                        rs.getString("nombre_materia"),
                        rs.getInt("creditos")
                ));
            }
        } catch (SQLException e) {
            System.out.println("Error al buscar materias: " + e.getMessage());
        }
        return lista;
    }
}