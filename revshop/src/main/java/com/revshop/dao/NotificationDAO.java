package com.revshop.dao;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import org.apache.log4j.Logger;

import com.revshop.model.Notification;
import com.revshop.util.DBConnection;

public class NotificationDAO {

    private static final Logger logger =
            Logger.getLogger(NotificationDAO.class);

    public List<Notification> getNotificationsByUser(int userId) {

        logger.info("Fetching notifications for userId=" + userId);

        List<Notification> list = new ArrayList<>();

        String sql =
            "SELECT message, created_at " +
            "FROM notifications WHERE user_id=? " +
            "ORDER BY created_at DESC";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, userId);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Notification n = new Notification();
                n.setMessage(rs.getString("message"));
                n.setCreatedAt(rs.getTimestamp("created_at"));
                list.add(n);
            }

        } catch (Exception e) {
            logger.error("Error fetching notifications", e);
        }
        return list;
    }
}
