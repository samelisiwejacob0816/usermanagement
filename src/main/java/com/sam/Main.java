package com.sam;

import com.sam.usermanagement.util.PasswordUtil;
import com.sam.usermanagement.dao.UserDAO;
import com.sam.usermanagement.config.DatabaseConfig;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== Testing User Management System ===\n");

        // Test 1: BCrypt Password Hashing
        System.out.println("1. Testing BCrypt Password Hashing:");
        String plainPassword = "admin123";
        String hashedPassword = PasswordUtil.hashPassword(plainPassword);

        System.out.println("   Plain password: " + plainPassword);
        System.out.println("   Hashed password: " + hashedPassword);
        System.out.println("   Hash length: " + hashedPassword.length() + " chars");
        System.out.println("   Is BCrypt hash? " + hashedPassword.startsWith("$2a$"));

        // Verify the hash
        boolean passwordMatches = PasswordUtil.verifyPassword(plainPassword, hashedPassword);
        System.out.println("   Verification result: " + passwordMatches);

        // Test 2: Database Connection
        System.out.println("\n2. Testing Database Connection:");
        try {
            DatabaseConfig.getConnection();
            System.out.println("   Database connection: SUCCESS");

            // Test 3: User Authentication
            System.out.println("\n3. Testing User Authentication:");
            UserDAO userDAO = new UserDAO();

            // Test admin credentials
            System.out.println("   Testing admin login...");
            var adminUser = userDAO.authenticate("admin", "admin123");
            if (adminUser != null) {
                System.out.println("   Admin authentication: SUCCESS");
                System.out.println("   Admin user: " + adminUser.getUsername());
                System.out.println("   Is admin: " + adminUser.isAdmin());
            } else {
                System.out.println("   Admin authentication: FAILED");
            }

            // Test regular user credentials
            System.out.println("\n   Testing user login...");
            var regularUser = userDAO.authenticate("user", "user123");
            if (regularUser != null) {
                System.out.println("   User authentication: SUCCESS");
                System.out.println("   Regular user: " + regularUser.getUsername());
                System.out.println("   Is admin: " + regularUser.isAdmin());
            } else {
                System.out.println("   User authentication: FAILED");
            }

        } catch (Exception e) {
            System.out.println("   Database connection: FAILED");
            System.out.println("   Error: " + e.getMessage());
            e.printStackTrace();
        }

        System.out.println("\n=== Testing Complete ===");
    }
}