package com.uniajc.vista;

import java.sql.Connection;

import com.uniajc.config.ConexionMySQLDatabase;

public class TestConexion {
    public static void main(String[] args) {
        try (Connection conn = ConexionMySQLDatabase.getConnection()) {
            System.out.println(" Conexión exitosa a MySQL");
        } catch (Exception e) {
            System.out.println(" Error en la conexión: " + e.getMessage());
        }
    }
}