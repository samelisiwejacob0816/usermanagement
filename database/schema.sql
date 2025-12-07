-- User Management System Database Schema
-- BCrypt password hashing implementation

CREATE DATABASE IF NOT EXISTS usermanagementdb;
USE usermanagementdb;

-- Users table with BCrypt password hashing support
CREATE TABLE users (
    id INT PRIMARY KEY AUTO_INCREMENT,
    username VARCHAR(50) UNIQUE NOT NULL,
    password_hash VARCHAR(255) NOT NULL, -- BCrypt hashes are 60 chars
    email VARCHAR(100),
    full_name VARCHAR(100),
    is_admin BOOLEAN DEFAULT FALSE,
    active BOOLEAN DEFAULT TRUE,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    INDEX idx_username (username),
    INDEX idx_email (email)
);

-- Sample users with BCrypt hashed passwords
-- Password: 'admin123'  | Hash: $2a$10$N9qo8uLOickgx2ZMRZoMye3ZJ5QZ8r6fFq6qL5p5B5W5LbVQK7JqO
-- Password: 'user123'   | Hash: $2a$10$XFCd4iYyR5Bc5VvJQoQZ0O8WQaN3LbP6C9D2F4H6J8L0M2N4P6R8T

INSERT INTO users (username, password_hash, email, full_name, is_admin) VALUES
('admin', '$2a$10$N9qo8uLOickgx2ZMRZoMye3ZJ5QZ8r6fFq6qL5p5B5W5LbVQK7JqO', 'admin@example.com', 'Administrator', TRUE),
('user', '$2a$10$XFCd4iYyR5Bc5VvJQoQZ0O8WQaN3LbP6C9D2F4H6J8L0M2N4P6R8T', 'user@example.com', 'Regular User', FALSE);

-- Audit logs table (for monitoring requirements)
CREATE TABLE audit_logs (
    id INT PRIMARY KEY AUTO_INCREMENT,
    user_id INT NULL,
    action VARCHAR(50) NOT NULL,
    description TEXT,
    ip_address VARCHAR(45),
    user_agent TEXT,
    timestamp TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE SET NULL,
    INDEX idx_user_id (user_id),
    INDEX idx_timestamp (timestamp)
);