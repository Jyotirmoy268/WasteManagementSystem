package com.wastemag.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import com.wastemag.model.User;
import com.wastemag.util.DBConnection;

public class UserDAO {

    // Method to register a new user
    public boolean registerUser(User user)
            throws ClassNotFoundException, SQLException {

        // Parameterized SQL query
        String sql = "INSERT INTO users "
                + "(name, email, phone, address, password) "
                + "VALUES (?, ?, ?, ?, ?)";

        // Try-with-resources automatically closes
        // Connection and PreparedStatement
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            // Set values for SQL placeholders
            ps.setString(1, user.getName());
            ps.setString(2, user.getEmail());
            ps.setString(3, user.getPhone());
            ps.setString(4, user.getAddress());
            ps.setString(5, user.getPassword());

            // executeUpdate returns affected row count
            int rows = ps.executeUpdate();

            // Return true if registration is successful
            return rows > 0;
        }
    }
    
    
 // Validate user login credentials
    public User loginUser(String email, String password)
            throws ClassNotFoundException, SQLException {

        String sql = "SELECT * FROM users "
                   + "WHERE email = ? AND password = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, email);
            ps.setString(2, password);

            // executeQuery() returns records from SELECT query
            try (ResultSet rs = ps.executeQuery()) {

                // next() checks whether a record exists
                if (rs.next()) {

                    User user = new User();

                    // Convert database record into Java object
                    user.setUserId(rs.getInt("user_id"));
                    user.setName(rs.getString("name"));
                    user.setEmail(rs.getString("email"));
                    user.setPhone(rs.getString("phone"));
                    user.setAddress(rs.getString("address"));

                    return user;
                }
            }
        }

        // Return null if credentials are incorrect
        return null;
    }
}