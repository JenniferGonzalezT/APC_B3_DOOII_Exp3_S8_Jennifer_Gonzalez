package com.cinesmagenta.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {
    private static final String URL = "jdbc:mysql://localhost:3306/Cine_DB?useSSL=false&serverTimezone=UTC&allowPublicKeyRetrieval=true";
    private static final String USERNAME = "root";
    private static final String PASSWORD = "123456789";
    
    private DBConnection() {}
    
    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USERNAME, PASSWORD);
    }
    
    public static String estadoConexion() {
        try (Connection con = DBConnection.getConnection()) {
            return "¡Conexión establecida con éxito!";
        } catch (SQLException e) {
            return "Hubo un error al conectar con la base de datos: " + e.getMessage();
        }
    }
}
