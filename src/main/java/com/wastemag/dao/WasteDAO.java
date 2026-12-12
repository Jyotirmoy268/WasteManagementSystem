package com.wastemag.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.ResultSet;
import java.util.List;
import java.util.ArrayList;

import com.wastemag.model.Waste;
import com.wastemag.util.DBConnection;

public class WasteDAO {

    // Insert waste product into database
    public boolean addWaste(Waste waste)
            throws ClassNotFoundException, SQLException {

        String sql = "INSERT INTO waste "
                   + "(name, category, description, quantity, price, image) "
                   + "VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, waste.getName());
            ps.setString(2, waste.getCategory());
            ps.setString(3, waste.getDescription());
            ps.setDouble(4, waste.getQuantity());
            ps.setDouble(5, waste.getPrice());
            ps.setString(6, waste.getImage());

            return ps.executeUpdate() > 0;
        }
    }
    
    
 // Retrieve all waste products
    public List<Waste> getAllWaste()
            throws ClassNotFoundException, SQLException {

        List<Waste> list = new ArrayList<>();

        String sql = "SELECT * FROM waste";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                Waste waste = new Waste();

                waste.setWasteId(rs.getInt("waste_id"));
                waste.setName(rs.getString("name"));
                waste.setCategory(rs.getString("category"));
                waste.setDescription(rs.getString("description"));
                waste.setQuantity(rs.getDouble("quantity"));
                waste.setPrice(rs.getDouble("price"));
                waste.setImage(rs.getString("image"));

                // Add product to list
                list.add(waste);
            }
        }

        return list;
    }
    
 // Retrieve a particular waste product
    public Waste getWasteById(int id)
            throws ClassNotFoundException, SQLException {

        String sql = "SELECT * FROM waste WHERE waste_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {

                    Waste waste = new Waste();

                    waste.setWasteId(rs.getInt("waste_id"));
                    waste.setName(rs.getString("name"));
                    waste.setCategory(rs.getString("category"));
                    waste.setDescription(rs.getString("description"));
                    waste.setQuantity(rs.getDouble("quantity"));
                    waste.setPrice(rs.getDouble("price"));
                    waste.setImage(rs.getString("image"));

                    return waste;
                }
            }
        }

        return null;
    }
    
 // Update existing waste product
    public boolean updateWaste(Waste waste)
            throws ClassNotFoundException, SQLException {

        String sql = "UPDATE waste SET name = ?, category = ?, "
                   + "description = ?, quantity = ?, price = ? "
                   + "WHERE waste_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, waste.getName());
            ps.setString(2, waste.getCategory());
            ps.setString(3, waste.getDescription());
            ps.setDouble(4, waste.getQuantity());
            ps.setDouble(5, waste.getPrice());
            ps.setInt(6, waste.getWasteId());

            return ps.executeUpdate() > 0;
        }
    }
    
 // Delete waste product using its ID
    public boolean deleteWaste(int id)
            throws ClassNotFoundException, SQLException {

        String sql = "DELETE FROM waste WHERE waste_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            return ps.executeUpdate() > 0;
        }
    }
}