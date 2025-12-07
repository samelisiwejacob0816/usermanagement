package com.sam.usermanagement.dao;


import com.sam.usermanagement.config.DatabaseConfig;
import com.sam.usermanagement.model.AuditLog;
import java.util.logging.Logger;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class AuditDAO {
    private static final Logger logger = Logger.getLogger(AuditDAO.class.getName());

    public boolean insertLog(AuditLog auditLog) {
        String sql = "INSERT INTO audit_logs (user_id, action, description, ip_address, user_agent) VALUES (?, ?, ?, ?, ?)";

        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            if (auditLog.getUserId() != null) {
                stmt.setLong(1, auditLog.getUserId());
            } else {
                stmt.setNull(1, Types.BIGINT);
            }

            stmt.setString(2, auditLog.getAction());
            stmt.setString(3, auditLog.getDescription());
            stmt.setString(4, auditLog.getIpAddress());
            stmt.setString(5, auditLog.getUserAgent());

            int affectedRows = stmt.executeUpdate();
            return affectedRows > 0;

        } catch (SQLException e) {
            logger.severe("Error inserting audit log - " + e.getMessage());
            return false;
        }
    }

    public List<AuditLog> getRecentLogs(int limit) {
        List<AuditLog> logs = new ArrayList<>();
        String sql = "SELECT * FROM audit_logs ORDER BY timestamp DESC LIMIT ?";

        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, limit);
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                logs.add(mapResultSetToAuditLog(rs));
            }
        } catch (SQLException e) {
            logger.severe("Error retrieving audit logs - " + e.getMessage());
        }
        return logs;
    }

    public List<AuditLog> getLogsByUser(Long userId) {
        List<AuditLog> logs = new ArrayList<>();
        String sql = "SELECT * FROM audit_logs WHERE user_id = ? ORDER BY timestamp DESC";

        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setLong(1, userId);
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                logs.add(mapResultSetToAuditLog(rs));
            }
        } catch (SQLException e) {
            logger.severe("Error retrieving audit logs for user: " + userId + " - " + e.getMessage());
        }
        return logs;
    }

    private AuditLog mapResultSetToAuditLog(ResultSet rs) throws SQLException {
        AuditLog log = new AuditLog();

        log.setId(rs.getLong("id"));
        long userId = rs.getLong("user_id");
        if (!rs.wasNull()) {
            log.setUserId(userId);
        }
        log.setAction(rs.getString("action"));
        log.setDescription(rs.getString("description"));
        log.setIpAddress(rs.getString("ip_address"));
        log.setUserAgent(rs.getString("user_agent"));
        log.setTimestamp(rs.getTimestamp("timestamp").toLocalDateTime());

        return log;
    }
}