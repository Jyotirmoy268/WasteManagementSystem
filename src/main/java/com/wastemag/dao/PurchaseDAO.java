package com.wastemag.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import java.util.ArrayList;
import java.util.List;

import com.wastemag.model.Purchase;
import com.wastemag.util.DBConnection;

public class PurchaseDAO {

    // Purchase waste and reduce available stock
    public boolean buyWaste(int userId, int wasteId,
                            double quantity)
            throws ClassNotFoundException, SQLException {

        if (!Double.isFinite(quantity) || quantity <= 0) {
            return false;
        }

        try (Connection con = DBConnection.getConnection()) {

            // Start database transaction
            con.setAutoCommit(false);

            try {

                String name;
                double price;
                double availableQuantity;

                // Retrieve product and lock its row
                String selectSql =
                    "SELECT * FROM waste "
                    + "WHERE waste_id = ? FOR UPDATE";

                try (PreparedStatement ps =
                        con.prepareStatement(selectSql)) {

                    ps.setInt(1, wasteId);

                    try (ResultSet rs = ps.executeQuery()) {

                        if (!rs.next()) {
                            con.rollback();
                            return false;
                        }

                        name = rs.getString("name");
                        price = rs.getDouble("price");
                        availableQuantity =
                            rs.getDouble("quantity");
                    }
                }

                // Check available stock
                if (quantity > availableQuantity) {

                    con.rollback();
                    return false;
                }

                // Calculate total price on server
                double totalPrice = quantity * price;

                // Save purchase information
                String insertSql =
                    "INSERT INTO purchases "
                    + "(user_id, waste_id, product_name, "
                    + "quantity, price, total_price) "
                    + "VALUES (?, ?, ?, ?, ?, ?)";

                try (PreparedStatement ps =
                        con.prepareStatement(insertSql)) {

                    ps.setInt(1, userId);
                    ps.setInt(2, wasteId);
                    ps.setString(3, name);
                    ps.setDouble(4, quantity);
                    ps.setDouble(5, price);
                    ps.setDouble(6, totalPrice);

                    ps.executeUpdate();
                }

                // Reduce available stock
                String updateSql =
                    "UPDATE waste SET quantity = quantity - ? "
                    + "WHERE waste_id = ?";

                try (PreparedStatement ps =
                        con.prepareStatement(updateSql)) {

                    ps.setDouble(1, quantity);
                    ps.setInt(2, wasteId);

                    ps.executeUpdate();
                }

                // Save both operations permanently
                con.commit();

                return true;

            } catch (SQLException e) {

                // Undo changes if an operation fails
                con.rollback();

                throw e;
            }
        }
    }

    // Retrieve purchases of a particular user
    public List<Purchase> getUserPurchases(int userId)
            throws ClassNotFoundException, SQLException {

        List<Purchase> list = new ArrayList<>();

        String sql = "SELECT * FROM purchases "
                   + "WHERE user_id = ? "
                   + "ORDER BY purchase_id DESC";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, userId);

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {

                    Purchase p = new Purchase();

                    p.setPurchaseId(rs.getInt("purchase_id"));
                    p.setUserId(rs.getInt("user_id"));
                    p.setProductName(rs.getString("product_name"));
                    p.setQuantity(rs.getDouble("quantity"));
                    p.setPrice(rs.getDouble("price"));
                    p.setTotalPrice(rs.getDouble("total_price"));
                    p.setPurchaseDate(
                        rs.getTimestamp("purchase_date"));

                    list.add(p);
                }
            }
        }

        return list;
    }

    // Retrieve all purchases for administrator
    public List<Purchase> getAllPurchases()
            throws ClassNotFoundException, SQLException {

        List<Purchase> list = new ArrayList<>();

        String sql = "SELECT p.*, u.name AS user_name "
                   + "FROM purchases p "
                   + "JOIN users u ON p.user_id = u.user_id "
                   + "ORDER BY p.purchase_id DESC";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                Purchase p = new Purchase();

                p.setPurchaseId(rs.getInt("purchase_id"));
                p.setUserId(rs.getInt("user_id"));
                p.setUserName(rs.getString("user_name"));
                p.setProductName(rs.getString("product_name"));
                p.setQuantity(rs.getDouble("quantity"));
                p.setPrice(rs.getDouble("price"));
                p.setTotalPrice(rs.getDouble("total_price"));
                p.setPurchaseDate(
                    rs.getTimestamp("purchase_date"));

                list.add(p);
            }
        }

        return list;
    }
}