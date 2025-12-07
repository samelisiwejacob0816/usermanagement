package com.sam.usermanagement.controller;

import com.sam.usermanagement.model.User;
import com.sam.usermanagement.dao.UserDAO;
import javax.servlet.*;
import javax.servlet.http.*;
import java.io.IOException;

public class LoginServlet extends HttpServlet {
    private UserDAO userDAO = new UserDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.getRequestDispatcher("/WEB-INF/views/login.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String username = request.getParameter("username");
        String password = request.getParameter("password");

        System.out.println("Login attempt for: " + username); // DEBUG

        try {
            User user = userDAO.authenticate(username, password);

            if (user != null) {
                System.out.println("Login SUCCESS for: " + username); // DEBUG
                HttpSession session = request.getSession();
                session.setAttribute("user", user);

                if (user.isAdmin()) {
                    response.sendRedirect("admin");
                } else {
                    response.sendRedirect("profile");
                }
            } else {
                System.out.println("Login FAILED for: " + username); // DEBUG
                request.setAttribute("error", "Invalid username or password");
                request.getRequestDispatcher("/WEB-INF/views/login.jsp").forward(request, response);
            }

        } catch (Exception e) {
            System.err.println("Login ERROR: " + e.getMessage());
            e.printStackTrace();
            request.setAttribute("error", "System error. Please try again.");
            request.getRequestDispatcher("/WEB-INF/views/login.jsp").forward(request, response);
        }
    }
}