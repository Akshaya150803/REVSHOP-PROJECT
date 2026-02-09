package com.revshop.service;

import com.revshop.dao.UserDAO;
import com.revshop.model.User;

public class UserService {

    private UserDAO userDAO = new UserDAO();

    // ================= REGISTER =================
    public boolean register(User user) {
        return userDAO.register(user);
    }

    // ================= LOGIN =================
    public User login(String email, String password) {
        return userDAO.login(email, password);
    }

    // ================= CHANGE PASSWORD =================
    public boolean changePassword(User user, String oldPwd, String newPwd) {
        return userDAO.changePassword(user.getUserId(), oldPwd, newPwd);
    }

    // ================= FORGOT PASSWORD =================
    public String getSecurityHint(String email) {
        return userDAO.getSecurityHint(email);
    }

    public boolean resetPassword(String email, String answer, String newPwd) {
        return userDAO.resetPassword(email, answer, newPwd);
    }
}
