package com.revshop.dao;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import org.apache.log4j.Logger;

import com.revshop.model.Product;
import com.revshop.util.DBConnection;

public class FavoriteDAO {

    private static final Logger logger =
            Logger.getLogger(FavoriteDAO.class);

    public void addFavorite(int userId, int productId) {

        logger.info("Add favorite | userId=" + userId +
                    ", productId=" + productId);

        String sql =
            "INSERT INTO favorites (favorite_id, user_id, product_id) " +
            "VALUES (favorites_seq.NEXTVAL, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, userId);
            ps.setInt(2, productId);
            ps.executeUpdate();

        } catch (Exception e) {
            logger.error("Error adding favorite", e);
        }
    }

    public List<Product> viewFavorites(int userId) {

        logger.info("Viewing favorites for userId=" + userId);

        List<Product> list = new ArrayList<>();

        String sql =
            "SELECT p.product_id, p.product_name, p.price " +
            "FROM favorites f " +
            "JOIN products p ON f.product_id = p.product_id " +
            "WHERE f.user_id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, userId);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Product p = new Product();
                p.setProductId(rs.getInt("product_id"));
                p.setProductName(rs.getString("product_name"));
                p.setPrice(rs.getDouble("price"));
                list.add(p);
            }

        } catch (Exception e) {
            logger.error("Error fetching favorites", e);
        }
        return list;
    }
}
