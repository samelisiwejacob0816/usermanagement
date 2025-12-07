package com.sam.usermanagement.dao;

import com.sam.usermanagement.config.DatabaseConfig;
import com.sam.usermanagement.model.User;
import org.mindrot.jbcrypt.BCrypt;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class UserDAO {

    public User authenticate(String username, String password) {
        System.out.println("=== DEBUG AUTH START ===");
        System.out.println("Username: " + username);
        System.out.println("Password provided (first 3 chars): " + (password != null ? password.substring(0, Math.min(3, password.length())) : "null"));

        String sql = "SELECT id, username, password_hash, email, full_name, is_admin FROM users WHERE username = ?";
        System.out.println("SQL: " + sql);

        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            System.out.println("Database connection successful!");
            stmt.setString(1, username);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                System.out.println("User found in database!");
                String storedHash = rs.getString("password_hash");
                System.out.println("Stored hash (first 30 chars): " + (storedHash != null ? storedHash.substring(0, Math.min(30, storedHash.length())) : "null"));
                System.out.println("Hash length: " + (storedHash != null ? storedHash.length() : "null"));

                // List all columns for debugging
                System.out.println("Column values:");
                System.out.println("  id: " + rs.getLong("id"));
                System.out.println("  username: " + rs.getString("username"));
                System.out.println("  email: " + rs.getString("email"));
                System.out.println("  full_name: " + rs.getString("full_name"));
                System.out.println("  is_admin: " + rs.getBoolean("is_admin"));

                if (storedHash != null && storedHash.length() >= 60) {
                    boolean passwordMatches = BCrypt.checkpw(password, storedHash);
                    System.out.println("BCrypt.checkpw result: " + passwordMatches);

                    if (passwordMatches) {
                        System.out.println("=== AUTH SUCCESS ===");
                        User user = new User();
                        user.setId(rs.getLong("id"));
                        user.setUsername(rs.getString("username"));
                        user.setEmail(rs.getString("email"));
                        user.setFullName(rs.getString("full_name"));
                        user.setAdmin(rs.getBoolean("is_admin"));
                        return user;
                    } else {
                        System.out.println("Password mismatch!");
                    }
                } else {
                    System.out.println("Invalid hash stored in database!");
                }
            } else {
                System.out.println("User NOT FOUND in database!");
            }

        } catch (SQLException e) {
            System.err.println("SQL Error: " + e.getMessage());
            e.printStackTrace();
        } catch (Exception e) {
            System.err.println("General Error: " + e.getMessage());
            e.printStackTrace();
        }

        System.out.println("=== AUTH FAILED ===");
        return null;
    }


    public List<User> getAllUsers() {
        List<User> users = new ArrayList<>();
        String sql = "SELECT id, username, email, full_name, is_admin FROM users ORDER BY id";

        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                User user = new User();
                user.setId(rs.getLong("id"));
                user.setUsername(rs.getString("username"));
                user.setEmail(rs.getString("email"));
                user.setFullName(rs.getString("full_name"));
                user.setAdmin(rs.getBoolean("is_admin"));
                users.add(user);
            }
        } catch (SQLException e) {
            System.err.println("Database ERROR in getAllUsers: " + e.getMessage());
            e.printStackTrace();
        }
        return users;
    }


    public boolean createUser(String firstName, String lastName, String username,
                              String email, String password, User.Role role) {
        String sql = "INSERT INTO users (username, password_hash, email, full_name, is_admin) VALUES (?, ?, ?, ?, ?)";

        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            String fullName = firstName + " " + lastName;
            String passwordHash = BCrypt.hashpw(password, BCrypt.gensalt());
            boolean isAdmin = (role == User.Role.ADMIN);

            stmt.setString(1, username);
            stmt.setString(2, passwordHash);
            stmt.setString(3, email);
            stmt.setString(4, fullName);
            stmt.setBoolean(5, isAdmin);

            int rowsAffected = stmt.executeUpdate();
            return rowsAffected > 0;

        } catch (SQLException e) {
            System.err.println("Database ERROR in createUser: " + e.getMessage());
            e.printStackTrace();
        }
        return false;
    }


    public boolean deactivateUser(long userId) {
        String sql = "DELETE FROM users WHERE id = ?";

        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setLong(1, userId);
            int rowsAffected = stmt.executeUpdate();
            return rowsAffected > 0;

        } catch (SQLException e) {
            System.err.println("Database ERROR in deactivateUser: " + e.getMessage());
            e.printStackTrace();
        }
        return false;
    }


    public User getUserById(long userId) {
        String sql = "SELECT id, username, email, full_name, is_admin FROM users WHERE id = ?";

        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setLong(1, userId);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                User user = new User();
                user.setId(rs.getLong("id"));
                user.setUsername(rs.getString("username"));
                user.setEmail(rs.getString("email"));
                user.setFullName(rs.getString("full_name"));
                user.setAdmin(rs.getBoolean("is_admin"));
                return user;
            }
        } catch (SQLException e) {
            System.err.println("Database ERROR in getUserById: " + e.getMessage());
            e.printStackTrace();
        }
        return null;
    }


    public boolean updatePassword(long userId, String newPassword) {
        String sql = "UPDATE users SET password_hash = ? WHERE id = ?";

        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            String passwordHash = BCrypt.hashpw(newPassword, BCrypt.gensalt());
            stmt.setString(1, passwordHash);
            stmt.setLong(2, userId);

            int rowsAffected = stmt.executeUpdate();
            return rowsAffected > 0;

        } catch (SQLException e) {
            System.err.println("Database ERROR in updatePassword: " + e.getMessage());
            e.printStackTrace();
        }
        return false;
    }
}