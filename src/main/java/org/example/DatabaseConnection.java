package org.example;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConnection implements AutoCloseable {

    private static final String DB_URL = System.getenv("PSQL_URL");
    private static final String DB_USER = System.getenv("PSQL_USER");
    private static final String DB_PASSWORD = System.getenv("PSQL_PASSWORD");

    private Connection conn;

    public DatabaseConnection() throws SQLException {
        conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);
    }

    @Override
    public void close() throws SQLException {
        if (conn != null && !conn.isClosed()) {
            conn.close();
        }
    }

    public Connection getConnection() {
        return conn;
    }
}