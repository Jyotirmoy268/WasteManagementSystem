package com.wastemag.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import com.wastemag.util.DBConnection;

public class AdminDAO {

    // Validate administrator credentials
    public boolean loginAdmin(String username, String password)
            throws ClassNotFoundException, SQLException {

        String sql = "SELECT admin_id FROM admins "
                   + "WHERE username = ? AND password = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, username);
            ps.setString(2, password);

            try (ResultSet rs = ps.executeQuery()) {

                // Returns true if matching record exists
                return rs.next();
            }
        }
    }
}