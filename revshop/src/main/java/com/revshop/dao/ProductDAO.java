package com.revshop.dao;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import org.apache.log4j.Logger;

import com.revshop.model.Product;
import com.revshop.util.DBConnection;

public class ProductDAO {

    private static final Logger logger =
            Logger.getLogger(ProductDAO.class);

    // ================= BUYER =================
    public List<Product> getAllProducts() {

        logger.info("Fetching all products");

        List<Product> list = new ArrayList<>();

        String sql =
            "SELECT product_id, product_name, description, price " +
            "FROM products";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Product p = new Product();
                p.setProductId(rs.getInt("product_id"));
                p.setProductName(rs.getString("product_name"));
                p.setDescription(rs.getString("description"));
                p.setPrice(rs.getDouble("price"));
                list.add(p);
            }

            logger.info("Products fetched count = " + list.size());

        } catch (Exception e) {
            logger.error("Error fetching products", e);
        }
        return list;
    }

    public Product getProductById(int productId) {

        logger.info("Fetching product details for productId=" + productId);

        String sql =
            "SELECT product_id, product_name, description, price " +
            "FROM products WHERE product_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, productId);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                Product p = new Product();
                p.setProductId(rs.getInt("product_id"));
                p.setProductName(rs.getString("product_name"));
                p.setDescription(rs.getString("description"));
                p.setPrice(rs.getDouble("price"));
                return p;
            }

        } catch (Exception e) {
            logger.error("Error fetching product by ID", e);
        }
        return null;
    }

    public List<Product> searchProducts(String keyword) {

        logger.info("Searching products with keyword=" + keyword);

        List<Product> list = new ArrayList<>();

        String sql =
            "SELECT product_id, product_name, price " +
            "FROM products WHERE LOWER(product_name) LIKE ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, "%" + keyword.toLowerCase() + "%");
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Product p = new Product();
                p.setProductId(rs.getInt("product_id"));
                p.setProductName(rs.getString("product_name"));
                p.setPrice(rs.getDouble("price"));
                list.add(p);
            }

        } catch (Exception e) {
            logger.error("Error searching products", e);
        }
        return list;
    }

    // ================= SELLER =================
    public int addProduct(Product product) {

        logger.info("Adding product by sellerId=" + product.getSellerId());

        int productId = -1;

        try (Connection con = DBConnection.getConnection()) {

            String seqSql = "SELECT products_seq.NEXTVAL FROM dual";
            PreparedStatement seqPs = con.prepareStatement(seqSql);
            ResultSet rs = seqPs.executeQuery();

            if (rs.next()) {
                productId = rs.getInt(1);
            }

            String sql =
                "INSERT INTO products " +
                "(product_id, seller_id, category_id, product_name, description, price, mrp, created_at) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?, SYSDATE)";

            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, productId);
            ps.setInt(2, product.getSellerId());
            ps.setInt(3, product.getCategoryId());
            ps.setString(4, product.getProductName());
            ps.setString(5, product.getDescription());
            ps.setDouble(6, product.getPrice());
            ps.setDouble(7, product.getMrp());
            ps.executeUpdate();

            logger.info("Product added successfully. productId=" + productId);

        } catch (Exception e) {
            logger.error("Error adding product", e);
        }
        return productId;
    }

    public List<Product> getProductsBySeller(int sellerId) {

        logger.info("Fetching products for sellerId=" + sellerId);

        List<Product> list = new ArrayList<>();

        String sql =
            "SELECT product_id, product_name, price " +
            "FROM products WHERE seller_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, sellerId);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Product p = new Product();
                p.setProductId(rs.getInt("product_id"));
                p.setProductName(rs.getString("product_name"));
                p.setPrice(rs.getDouble("price"));
                list.add(p);
            }

        } catch (Exception e) {
            logger.error("Error fetching seller products", e);
        }
        return list;
    }

    public boolean updateProduct(int productId, int sellerId,
                                 double price, double mrp, String desc) {

        logger.info("Updating productId=" + productId +
                    " by sellerId=" + sellerId);

        String sql =
            "UPDATE products SET price=?, mrp=?, description=? " +
            "WHERE product_id=? AND seller_id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setDouble(1, price);
            ps.setDouble(2, mrp);
            ps.setString(3, desc);
            ps.setInt(4, productId);
            ps.setInt(5, sellerId);

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            logger.error("Error updating product", e);
        }
        return false;
    }

    public boolean deleteProduct(int productId, int sellerId) {

        logger.warn("Deleting productId=" + productId +
                    " by sellerId=" + sellerId);

        String sql =
            "DELETE FROM products WHERE product_id=? AND seller_id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, productId);
            ps.setInt(2, sellerId);
            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            logger.error("Error deleting product", e);
        }
        return false;
    }
}
