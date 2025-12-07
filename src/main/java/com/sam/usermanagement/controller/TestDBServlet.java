package com.sam.usermanagement.controller;

import com.sam.usermanagement.config.DatabaseConfig;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.Statement;


public class TestDBServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        resp.setContentType("text/html");
        PrintWriter out = resp.getWriter();
        out.println("<h1>Database Connection Test</h1>");

        try {
            Connection conn = DatabaseConfig.getConnection();
            out.println("<p style='color: green;'>✅ SUCCESS: Got database connection</p>");

            // Test a simple query
            Statement stmt = conn.createStatement();
            stmt.execute("SELECT 1");
            out.println("<p style='color: green;'>✅ SUCCESS: Query executed successfully</p>");

            conn.close();
            out.println("<p style='color: green;'>✅ SUCCESS: Connection closed properly</p>");

        } catch (Exception e) {
            out.println("<p style='color: red;'>❌ FAILED: " + e.getMessage() + "</p>");
            e.printStackTrace(out);
        }

        out.println("<hr>");
        out.println("<a href='login'>Go to Login</a>");
    }
}
