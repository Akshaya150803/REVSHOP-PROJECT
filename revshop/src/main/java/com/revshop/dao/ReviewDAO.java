package com.revshop.dao;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import org.apache.log4j.Logger;

import com.revshop.model.Review;
import com.revshop.util.DBConnection;

public class ReviewDAO {

    private static final Logger logger =
            Logger.getLogger(ReviewDAO.class);

    public boolean addReview(Review review) {

        logger.info("Adding review | userId=" + review.getUserId() +
                    ", productId=" + review.getProductId());

        String sql =
            "INSERT INTO reviews " +
            "(review_id, product_id, user_id, rating, review_comment, created_at) " +
            "VALUES (reviews_seq.NEXTVAL, ?, ?, ?, ?, SYSDATE)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, review.getProductId());
            ps.setInt(2, review.getUserId());
            ps.setInt(3, review.getRating());
            ps.setString(4, review.getReviewComment());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            logger.error("Error adding review", e);
        }
        return false;
    }

    public List<Review> getReviewsByProduct(int productId) {

        logger.info("Fetching reviews for productId=" + productId);

        List<Review> list = new ArrayList<>();

        String sql =
            "SELECT rating, review_comment, created_at " +
            "FROM reviews WHERE product_id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, productId);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Review r = new Review();
                r.setRating(rs.getInt("rating"));
                r.setReviewComment(rs.getString("review_comment"));
                r.setCreatedAt(rs.getDate("created_at"));
                list.add(r);
            }

        } catch (Exception e) {
            logger.error("Error fetching reviews", e);
        }
        return list;
    }

    public void viewReviewsBySeller(int sellerId) {

        logger.info("Fetching reviews for sellerId=" + sellerId);

        String sql =
            "SELECT p.product_name, r.rating, r.review_comment " +
            "FROM reviews r " +
            "JOIN products p ON r.product_id = p.product_id " +
            "WHERE p.seller_id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, sellerId);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                System.out.println(
                    rs.getString("product_name") +
                    " | Rating: " + rs.getInt("rating") +
                    " | " + rs.getString("review_comment")
                );
            }

        } catch (Exception e) {
            logger.error("Error fetching seller reviews", e);
        }
    }
}
