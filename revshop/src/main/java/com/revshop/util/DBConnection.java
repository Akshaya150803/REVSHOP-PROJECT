package com.revshop.util;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {
	public static Connection getConnection() {
	    try {
	        return DriverManager.getConnection(
	            "jdbc:oracle:thin:@localhost:1521/XEPDB1",
	            "revshop",
	            "revshop123"
	        );
	    } catch (Exception e) {
	        throw new RuntimeException("Database connection failed", e);
	    }
	}

    
}
