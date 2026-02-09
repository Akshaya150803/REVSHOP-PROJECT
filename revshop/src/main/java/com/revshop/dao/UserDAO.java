package com.revshop.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import org.apache.log4j.Logger;

import com.revshop.model.User;
import com.revshop.util.DBConnection;

public class UserDAO {

    private static final Logger logger = Logger.getLogger(UserDAO.class);

    // ================= LOGIN =================
    public User login(String email, String password) {

        String sql = "SELECT * FROM users WHERE email = ? AND password = ?";

        logger.info("Login attempt for email: " + email);

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, email);
            ps.setString(2, password);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                User u = new User();
                u.setUserId(rs.getInt("user_id"));
                u.setFullName(rs.getString("full_name"));
                u.setEmail(rs.getString("email"));
                u.setRole(rs.getString("role"));

                logger.info("Login successful for email: " + email);
                return u;
            } else {
                logger.warn("Invalid login attempt for email: " + email);
            }

        } catch (Exception e) {
            logger.error("Error during login", e);
        }
        return null;
    }

    // ================= REGISTER =================
    public boolean register(User u) {

        String sql =
            "INSERT INTO users " +
            "(user_id, full_name, email, password, role, security_hint, security_answer, created_at) " +
            "VALUES (users_seq.NEXTVAL, ?, ?, ?, ?, ?, ?, SYSDATE)";

        logger.info("Registering user: " + u.getEmail());

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, u.getFullName());
            ps.setString(2, u.getEmail());
            ps.setString(3, u.getPassword());
            ps.setString(4, u.getRole());
            ps.setString(5, u.getSecurityHint());
            ps.setString(6, u.getSecurityAnswer());

            boolean result = ps.executeUpdate() > 0;

            if (result) {
                logger.info("User registered successfully: " + u.getEmail());
            }

            return result;

        } catch (Exception e) {
            logger.error("Error during registration", e);
        }
        return false;
    }

    // ================= CHANGE PASSWORD =================
    public boolean changePassword(int userId, String oldPwd, String newPwd) {

        String sql =
            "UPDATE users SET password = ? WHERE user_id = ? AND password = ?";

        logger.info("Password change requested for userId: " + userId);

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, newPwd);
            ps.setInt(2, userId);
            ps.setString(3, oldPwd);

            boolean updated = ps.executeUpdate() > 0;

            if (updated) {
                logger.info("Password changed successfully for userId: " + userId);
            } else {
                logger.warn("Password change failed for userId: " + userId);
            }

            return updated;

        } catch (Exception e) {
            logger.error("Error changing password", e);
        }
        return false;
    }

    // ================= FORGOT PASSWORD : GET HINT =================
    public String getSecurityHint(String email) {

        String sql = "SELECT security_hint FROM users WHERE email = ?";

        logger.info("Fetching security hint for email: " + email);

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, email);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return rs.getString("security_hint");
            }

        } catch (Exception e) {
            logger.error("Error fetching security hint", e);
        }
        return null;
    }

    // ================= FORGOT PASSWORD : RESET =================
    public boolean resetPassword(String email, String answer, String newPwd) {

        String sql =
            "UPDATE users SET password = ? " +
            "WHERE email = ? AND security_answer = ?";

        logger.info("Reset password attempt for email: " + email);

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, newPwd);
            ps.setString(2, email);
            ps.setString(3, answer);

            boolean updated = ps.executeUpdate() > 0;

            if (updated) {
                logger.info("Password reset successful for email: " + email);
            } else {
                logger.warn("Password reset failed (wrong answer) for email: " + email);
            }

            return updated;

        } catch (Exception e) {
            logger.error("Error resetting password", e);
        }
        return false;
    }
}
