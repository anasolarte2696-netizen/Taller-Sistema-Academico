package com.uniajc.config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexionMySQLDatabase {
    private static final String URL = "jdbc:mysql://localhost:3306/universidad";
    private static final String USER = "root"; 
    private static final String PASSWORD = "ana1234"; 

    public static Connection getConnection() throws SQLException {
        try {
            // 🔹 Cargar el driver de MySQL
            Class.forName("com.mysql.cj.jdbc.Driver");
            return DriverManager.getConnection(URL, USER, PASSWORD);
        } catch (ClassNotFoundException e) {
            throw new SQLException("Driver MySQL no encontrado: " + e.getMessage());
        }
    }
}
