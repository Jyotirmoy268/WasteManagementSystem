package com.wastemag.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {

    // Database URL: protocol, hostname, port and database name
    private static final String URL =
            "jdbc:mysql://localhost:3306/waste_management";

    // MySQL credentials
    private static final String USER = "root";
    private static final String PASSWORD = "jyoti1@";

    // Static method: can be called without creating an object
    public static Connection getConnection()
            throws ClassNotFoundException, SQLException {

        // Load MySQL JDBC driver
        Class.forName("com.mysql.cj.jdbc.Driver");

        // Establish and return database connection
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}