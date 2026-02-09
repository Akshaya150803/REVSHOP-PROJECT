package com.revshop.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.List;

import org.apache.log4j.Logger;

import com.revshop.model.CartItem;
import com.revshop.model.Order;
import com.revshop.util.DBConnection;

public class OrderDAO {

    private static final Logger logger =
            Logger.getLogger(OrderDAO.class);

    // ================= PLACE ORDER =================
    public int placeOrder(Order order, List<CartItem> cartItems) {

        int orderId = -1;
        logger.info("Placing order for userId=" + order.getUserId());

        try (Connection con = DBConnection.getConnection()) {

            // 1️⃣ Get order ID
            String seqSql = "SELECT orders_seq.NEXTVAL FROM dual";
            PreparedStatement seqPs = con.prepareStatement(seqSql);
            ResultSet rsSeq = seqPs.executeQuery();

            if (rsSeq.next()) {
                orderId = rsSeq.getInt(1);
            }

            logger.info("Generated orderId=" + orderId);

            // 2️⃣ Insert into orders
            String orderSql =
                "INSERT INTO orders " +
                "(order_id, user_id, total_amount, order_status, created_at) " +
                "VALUES (?, ?, ?, 'PLACED', SYSDATE)";

            PreparedStatement orderPs = con.prepareStatement(orderSql);
            orderPs.setInt(1, orderId);
            orderPs.setInt(2, order.getUserId());
            orderPs.setDouble(3, order.getTotalAmount());
            orderPs.executeUpdate();

            logger.info("Order inserted into orders table");

            // 3️⃣ Insert order items
            String itemSql =
                "INSERT INTO order_items " +
                "(order_item_id, order_id, product_id, quantity, price) " +
                "VALUES (order_items_seq.NEXTVAL, ?, ?, ?, ?)";

            PreparedStatement itemPs = con.prepareStatement(itemSql);

            for (CartItem ci : cartItems) {
                itemPs.setInt(1, orderId);
                itemPs.setInt(2, ci.getProductId());
                itemPs.setInt(3, ci.getQuantity());
                itemPs.setDouble(4, ci.getPrice());
                itemPs.executeUpdate();
            }

            logger.info("Order items inserted successfully");

            // 4️⃣ Buyer notification
            String buyerNotif =
                "INSERT INTO notifications " +
                "(notification_id, user_id, message, created_at) " +
                "VALUES (notifications_seq.NEXTVAL, ?, ?, SYSDATE)";

            PreparedStatement bn = con.prepareStatement(buyerNotif);
            bn.setInt(1, order.getUserId());
            bn.setString(2,
                "Your order #" + orderId + " has been placed successfully");
            bn.executeUpdate();

            logger.info("Buyer notification created");

            // 5️⃣ Seller notifications
            String sellerNotif =
                "INSERT INTO notifications " +
                "(notification_id, user_id, message, created_at) " +
                "SELECT notifications_seq.NEXTVAL, p.seller_id, ?, SYSDATE " +
                "FROM products p " +
                "JOIN order_items oi ON p.product_id = oi.product_id " +
                "WHERE oi.order_id = ?";

            PreparedStatement sn = con.prepareStatement(sellerNotif);
            sn.setString(1,
                "New order received. Order ID: " + orderId);
            sn.setInt(2, orderId);
            sn.executeUpdate();

            logger.info("Seller notifications created");

        } catch (Exception e) {
            logger.error("Error placing order", e);
        }

        return orderId;
    }

    // ================= BUYER ORDER HISTORY =================
    public void viewOrdersByUser(int userId) {

        logger.info("Fetching orders for buyer userId=" + userId);

        String sql =
            "SELECT order_id, total_amount, order_status, created_at " +
            "FROM orders WHERE user_id = ? ORDER BY order_id DESC";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, userId);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                System.out.println(
                    "Order#" + rs.getInt("order_id") +
                    " | ₹" + rs.getDouble("total_amount") +
                    " | " + rs.getString("order_status") +
                    " | " + rs.getDate("created_at")
                );
            }

        } catch (Exception e) {
            logger.error("Error fetching buyer orders", e);
        }
    }

    // ================= SELLER VIEW ORDERS =================
    public void viewOrdersBySeller(int sellerId) {

        logger.info("Fetching orders for sellerId=" + sellerId);

        String sql =
            "SELECT o.order_id, p.product_name, oi.quantity, o.created_at " +
            "FROM orders o " +
            "JOIN order_items oi ON o.order_id = oi.order_id " +
            "JOIN products p ON oi.product_id = p.product_id " +
            "WHERE p.seller_id = ? " +
            "ORDER BY o.order_id DESC";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, sellerId);
            ResultSet rs = ps.executeQuery();

            boolean found = false;

            while (rs.next()) {
                found = true;
                System.out.println(
                    "Order#" + rs.getInt("order_id") +
                    " | " + rs.getString("product_name") +
                    " | Qty: " + rs.getInt("quantity") +
                    " | " + rs.getDate("created_at")
                );
            }

            if (!found) {
                System.out.println("No orders found");
            }

        } catch (Exception e) {
            logger.error("Error fetching seller orders", e);
        }
    }
}
