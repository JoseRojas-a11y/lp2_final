/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package server.inventory.repository;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Simple Singleton for DB connection pool (single connection for brevity).
 * In production usa un pool (HikariCP).
 */
public class DBConnection {
    private static DBConnection instance;
    private final Connection connection;

    private final String url = "jdbc:mysql://localhost:3306/inventory_db?useSSL=false&serverTimezone=UTC";
    private final String user = "root";
    private final String pass = "JoSeSiTo%_10"; // cambia por tus credenciales

    private DBConnection() throws SQLException {
        this.connection = DriverManager.getConnection(url, user, pass);
    }

    public static synchronized DBConnection getInstance() {
        if (instance == null) {
            try {
                instance = new DBConnection();
            } catch (SQLException e) {
                throw new RuntimeException("Unable to connect DB: " + e.getMessage(), e);
            }
        }
        return instance;
    }

    public Connection getConnection() {
        return connection;
    }
}

