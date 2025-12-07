package com.sam.usermanagement.config;

import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;
import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.SQLException;

public class DatabaseConfig {
    private static DataSource dataSource;


    private static final String DB_URL = "jdbc:mysql://localhost:3306/usermanagementdb?useSSL=false";
    private static final String DB_USER = "root";
    private static final String DB_PASSWORD = "";

    static {
        try {
            HikariConfig config = new HikariConfig();
            config.setJdbcUrl(DB_URL);
            config.setUsername(DB_USER);
            config.setPassword(DB_PASSWORD);

            config.setMaximumPoolSize(10);
            config.setMinimumIdle(5);

            dataSource = new HikariDataSource(config);
            System.out.println("Database connection pool initialized.");

        } catch (Exception e) {
            System.err.println("Failed to initialize database. Using fallback mode.");
            dataSource = null;
        }
    }

    public static Connection getConnection() throws SQLException {
        if (dataSource == null) {
            throw new SQLException("Database not configured");
        }
        return dataSource.getConnection();
    }
}