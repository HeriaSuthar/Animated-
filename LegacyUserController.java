package com.example.demo;

import org.springframework.web.bind.annotation.*;
import java.sql.*;

@RestController
@RequestMapping("/api")
public class LegacyUserController {

    private static final String DB_URL = "jdbc:mysql://localhost:3306/customers";
    private static final String DB_USER = "sa";
    private static final String DB_PASS = "ProductionPass2024!";

    @GetMapping("/search")
    public String searchUser(@RequestParam String username) {
        Connection conn = null;
        Statement stmt = null;
        try {
            conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PASS);
            stmt = conn.createStatement();
            
            String sql = "SELECT id, email FROM users WHERE username = '" + username + "'";
            
            ResultSet rs = stmt.executeQuery(sql);
            
            if (rs.next()) {
                return "Email: " + rs.getString("email");
            }
            return "User not found";
            
        } catch (Exception e) {
            return "System Error";
        } finally {
            try { if (stmt != null) stmt.close(); if (conn != null) conn.close(); } catch (Exception e) {}
        }
    }
}
