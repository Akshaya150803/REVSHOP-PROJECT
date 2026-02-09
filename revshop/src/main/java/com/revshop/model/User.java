package com.revshop.model;

public class User {

    private int userId;
    private String fullName;
    private String email;
    private String password;
    private String role;

    private String securityHint;
    private String securityAnswer;

    // ===== Getters and Setters =====

    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        // Enforce DB constraint style (BUYER / SELLER)
        this.role = role.toUpperCase();
    }

    public String getSecurityHint() {
        return securityHint;
    }

    public void setSecurityHint(String securityHint) {
        this.securityHint = securityHint;
    }

    public String getSecurityAnswer() {
        return securityAnswer;
    }

    public void setSecurityAnswer(String securityAnswer) {
        this.securityAnswer = securityAnswer;
    }
}
