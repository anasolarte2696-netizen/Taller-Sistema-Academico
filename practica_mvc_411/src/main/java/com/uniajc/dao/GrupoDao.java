package com.uniajc.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import com.uniajc.Modelo.Grupo;
import com.uniajc.config.ConexionMySQLDatabase;

public class GrupoDao {

    public void insertar(Grupo grupo) throws Exception {
        String sql = "INSERT INTO grupo (id_grupo, id_materia, id_docente, aula, horario) VALUES (?, ?, ?, ?, ?)";
        try (Connection conn = ConexionMySQLDatabase.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, grupo.getId_grupo());
            ps.setInt(2, grupo.getId_materia());
            ps.setInt(3, grupo.getId_docente());
            ps.setString(4, grupo.getAula());
            ps.setString(5, grupo.getHorario());
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new Exception("Error al insertar grupo: " + e.getMessage());
        }
    }

    public List<Grupo> listar() {
        List<Grupo> lista = new ArrayList<>();
        String sql = "SELECT * FROM grupo";
        try (Connection conn = ConexionMySQLDatabase.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                lista.add(new Grupo(
                        rs.getInt("id_grupo"),
                        rs.getInt("id_materia"),
                        rs.getInt("id_docente"),
                        rs.getString("aula"),
                        rs.getString("horario")
                ));
            }
        } catch (SQLException e) {
            System.out.println("Error al listar grupos: " + e.getMessage());
        }
        return lista;
    }

    public void actualizar(Grupo grupo) throws Exception {
        String sql = "UPDATE grupo SET id_materia=?, id_docente=?, aula=?, horario=? WHERE id_grupo=?";
        try (Connection conn = ConexionMySQLDatabase.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, grupo.getId_materia());
            ps.setInt(2, grupo.getId_docente());
            ps.setString(3, grupo.getAula());
            ps.setString(4, grupo.getHorario());
            ps.setInt(5, grupo.getId_grupo());
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new Exception("Error al actualizar grupo: " + e.getMessage());
        }
    }

    public void eliminar(int id) throws Exception {
        String sql = "DELETE FROM grupo WHERE id_grupo=?";
        try (Connection conn = ConexionMySQLDatabase.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new Exception("Error al eliminar grupo: " + e.getMessage());
        }
    }

    public List<Grupo> buscarPorId(int id) {
        List<Grupo> lista = new ArrayList<>();
        String sql = "SELECT * FROM grupo WHERE id_grupo = ?";
        try (Connection conn = ConexionMySQLDatabase.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                lista.add(new Grupo(
                        rs.getInt("id_grupo"),
                        rs.getInt("id_materia"),
                        rs.getInt("id_docente"),
                        rs.getString("aula"),
                        rs.getString("horario")
                ));
            }
        } catch (SQLException e) {
            System.out.println("Error al buscar grupo: " + e.getMessage());
        }
        return lista;
    }
}