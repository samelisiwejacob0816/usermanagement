package com.sam.usermanagement.controller;

import com.sam.usermanagement.dao.AuditDAO;
import com.sam.usermanagement.model.AuditLog;
import com.sam.usermanagement.model.User;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;
import java.util.List;


public class AuditLogServlet extends HttpServlet {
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

        // Get audit logs
        List<AuditLog> auditLogs = auditDAO.getRecentLogs(100);
        request.setAttribute("auditLogs", auditLogs);
        request.setAttribute("admin", user);

        request.getRequestDispatcher("/WEB-INF/views/audit.jsp").forward(request, response);
    }
}
