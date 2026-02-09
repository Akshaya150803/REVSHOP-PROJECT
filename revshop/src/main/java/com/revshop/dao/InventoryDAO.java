package com.revshop.dao;

import java.sql.*;

import org.apache.log4j.Logger;

import com.revshop.model.Inventory;
import com.revshop.util.DBConnection;

public class InventoryDAO {

    private static final Logger logger =
            Logger.getLogger(InventoryDAO.class);

    public boolean addInventory(Inventory inv) {

        logger.info("Adding inventory for productId=" + inv.getProductId());

        String sql =
            "INSERT INTO inventory (product_id, stock_qty, threshold) " +
            "VALUES (?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, inv.getProductId());
            ps.setInt(2, inv.getStockQty());
            ps.setInt(3, inv.getThreshold());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            logger.error("Error adding inventory", e);
        }
        return false;
    }

    public void showLowStockAlerts(int sellerId) {

        logger.info("Checking low stock for sellerId=" + sellerId);

        String sql =
            "SELECT p.product_name, i.stock_qty, i.threshold " +
            "FROM inventory i " +
            "JOIN products p ON i.product_id = p.product_id " +
            "WHERE p.seller_id=? AND i.stock_qty < i.threshold";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, sellerId);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                System.out.println(
                    "LOW STOCK → " +
                    rs.getString("product_name") +
                    " | Stock: " + rs.getInt("stock_qty")
                );
            }

        } catch (Exception e) {
            logger.error("Error fetching stock alerts", e);
        }
    }
}
