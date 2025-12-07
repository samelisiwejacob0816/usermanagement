package com.sam.usermanagement.controller;

import com.sam.usermanagement.model.User;
import com.sam.usermanagement.dao.UserDAO;
import com.sam.usermanagement.dao.AuditDAO;
import com.sam.usermanagement.model.AuditLog;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;
import java.util.List;


public class AdminServlet extends HttpServlet {
    private UserDAO userDAO = new UserDAO();
    private AuditDAO auditDAO = new AuditDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);
        if (session == null) {
            response.sendRedirect("login");
            return;
        }

        User user = (User) session.getAttribute("user");
        if (user == null || !user.isAdmin()) {
            response.sendError(HttpServletResponse.SC_FORBIDDEN, "Admin access required");
            return;
        }

        // Get all users for the admin panel
        List<User> users = userDAO.getAllUsers();
        request.setAttribute("users", users);
        request.setAttribute("admin", user);

        // Get audit logs
        List<AuditLog> recentLogs = auditDAO.getRecentLogs(50);
        request.setAttribute("recentLogs", recentLogs);

        request.getRequestDispatcher("/WEB-INF/views/admin.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);
        if (session == null) {
            response.sendRedirect("login");
            return;
        }

        User admin = (User) session.getAttribute("user");
        if (admin == null || !admin.isAdmin()) {
            response.sendError(HttpServletResponse.SC_FORBIDDEN, "Admin access required");
            return;
        }

        String action = request.getParameter("action");

        try {
            if ("createUser".equals(action)) {
                createUser(request, response, admin);
            } else if ("deactivateUser".equals(action)) {
                deactivateUser(request, response, admin);
            } else if ("resetPassword".equals(action)) {
                resetPassword(request, response, admin);
            } else {
                session.setAttribute("error", "Invalid action");
                response.sendRedirect("admin");
            }
        } catch (Exception e) {
            session.setAttribute("error", "Error: " + e.getMessage());
            response.sendRedirect("admin");
        }
    }

    private void createUser(HttpServletRequest request, HttpServletResponse response, User admin)
            throws IOException {

        String username = request.getParameter("username");
        String email = request.getParameter("email");
        String firstName = request.getParameter("firstName");
        String lastName = request.getParameter("lastName");
        String role = request.getParameter("role");
        String tempPassword = generateTempPassword();

        boolean success = userDAO.createUser(username, tempPassword, email,
                firstName, lastName,
                User.Role.valueOf(role.toUpperCase()));

        if (success) {
            // Log action
            AuditLog auditLog = new AuditLog();
            auditLog.setUserId(admin.getId());
            auditLog.setAction("USER_CREATED");
            auditLog.setDescription("Created user: " + username + " (role: " + role + ")");
            auditLog.setIpAddress(request.getRemoteAddr());
            auditLog.setUserAgent(request.getHeader("User-Agent"));
            auditDAO.insertLog(auditLog);

            request.getSession().setAttribute("success",
                    "User created successfully. Temporary password: " + tempPassword);
        } else {
            request.getSession().setAttribute("error", "Failed to create user. Username/email might already exist.");
        }

        response.sendRedirect("admin");
    }

    private void deactivateUser(HttpServletRequest request, HttpServletResponse response, User admin)
            throws IOException {

        try {
            long userId = Long.parseLong(request.getParameter("userId"));

            if (userId == admin.getId()) {
                request.getSession().setAttribute("error", "Cannot deactivate your own account");
                response.sendRedirect("admin");
                return;
            }

            boolean success = userDAO.deactivateUser(userId);

            if (success) {
                User targetUser = userDAO.getUserById(userId);

                // Log action
                AuditLog auditLog = new AuditLog();
                auditLog.setUserId(admin.getId());
                auditLog.setAction("USER_DEACTIVATED");
                auditLog.setDescription("Deactivated user: " + targetUser.getUsername());
                auditLog.setIpAddress(request.getRemoteAddr());
                auditLog.setUserAgent(request.getHeader("User-Agent"));
                auditDAO.insertLog(auditLog);

                request.getSession().setAttribute("success", "User deactivated successfully");
            } else {
                request.getSession().setAttribute("error", "Failed to deactivate user");
            }
        } catch (NumberFormatException e) {
            request.getSession().setAttribute("error", "Invalid user ID");
        }

        response.sendRedirect("admin");
    }

    private void resetPassword(HttpServletRequest request, HttpServletResponse response, User admin)
            throws IOException {

        try {
            long userId = Long.parseLong(request.getParameter("userId"));
            String tempPassword = generateTempPassword();

            boolean success = userDAO.updatePassword(userId, tempPassword);

            if (success) {
                User targetUser = userDAO.getUserById(userId);

                // Log action
                AuditLog auditLog = new AuditLog();
                auditLog.setUserId(admin.getId());
                auditLog.setAction("PASSWORD_RESET");
                auditLog.setDescription("Reset password for user: " + targetUser.getUsername());
                auditLog.setIpAddress(request.getRemoteAddr());
                auditLog.setUserAgent(request.getHeader("User-Agent"));
                auditDAO.insertLog(auditLog);

                request.getSession().setAttribute("success",
                        "Password reset successfully. New temporary password: " + tempPassword);
            } else {
                request.getSession().setAttribute("error", "Failed to reset password");
            }
        } catch (NumberFormatException e) {
            request.getSession().setAttribute("error", "Invalid user ID");
        }

        response.sendRedirect("admin");
    }

    private String generateTempPassword() {
        String chars = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789";
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 8; i++) {
            int index = (int) (Math.random() * chars.length());
            sb.append(chars.charAt(index));
        }
        return sb.toString();
    }
}