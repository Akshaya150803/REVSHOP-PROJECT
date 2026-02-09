package com.revshop.dao;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import org.apache.log4j.Logger;

import com.revshop.model.CartItem;
import com.revshop.util.DBConnection;

public class CartDAO {

    private static final Logger logger =
            Logger.getLogger(CartDAO.class);

    public void addToCart(int userId, int productId, int quantity) {

        logger.info("Add to cart | userId=" + userId +
                    ", productId=" + productId +
                    ", qty=" + quantity);

        String sql =
            "INSERT INTO cart_items " +
            "(cart_item_id, user_id, product_id, quantity) " +
            "VALUES (cart_items_seq.NEXTVAL, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, userId);
            ps.setInt(2, productId);
            ps.setInt(3, quantity);
            ps.executeUpdate();

        } catch (Exception e) {
            logger.error("Error adding to cart", e);
        }
    }

    public void removeFromCart(int userId, int productId) {

        logger.info("Remove from cart | userId=" + userId +
                    ", productId=" + productId);

        String sql =
            "DELETE FROM cart_items WHERE user_id=? AND product_id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, userId);
            ps.setInt(2, productId);
            ps.executeUpdate();

        } catch (Exception e) {
            logger.error("Error removing from cart", e);
        }
    }

    public List<CartItem> viewCart(int userId) {

        logger.info("Viewing cart for userId=" + userId);

        List<CartItem> list = new ArrayList<>();

        String sql =
            "SELECT p.product_id, p.product_name, p.price, c.quantity " +
            "FROM cart_items c " +
            "JOIN products p ON c.product_id = p.product_id " +
            "WHERE c.user_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, userId);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                CartItem ci = new CartItem();
                ci.setProductId(rs.getInt("product_id"));
                ci.setProductName(rs.getString("product_name"));
                ci.setPrice(rs.getDouble("price"));
                ci.setQuantity(rs.getInt("quantity"));
                list.add(ci);
            }

        } catch (Exception e) {
            logger.error("Error viewing cart", e);
        }
        return list;
    }

    public void clearCart(int userId) {

        logger.info("Clearing cart for userId=" + userId);

        String sql = "DELETE FROM cart_items WHERE user_id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, userId);
            ps.executeUpdate();

        } catch (Exception e) {
            logger.error("Error clearing cart", e);
        }
    }
}
