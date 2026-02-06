package com.meet.backend.db;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Db {

    private static final String URL = "jdbc:mysql://localhost:3306/backend_db";
    private static final String USER = "root";
    private static final String PASSWORD = "darkknightrises";

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
    
}
