package com.wastemag.servlet;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.wastemag.dao.AdminDAO;

@WebServlet("/admin-login")
public class AdminLoginServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        // Receive login credentials
        String username = request.getParameter("username");
        String password = request.getParameter("password");

        AdminDAO dao = new AdminDAO();

        try {

            if (dao.loginAdmin(username, password)) {

                // Remove previous session
                HttpSession oldSession = request.getSession(false);

                if (oldSession != null) {
                    oldSession.invalidate();
                }

                // Create new admin session
                HttpSession session = request.getSession();

                session.setAttribute("admin", username);

                session.setMaxInactiveInterval(30 * 60);

                response.sendRedirect("admin-dashboard.jsp");

            } else {

                response.sendRedirect("admin-login.jsp?error=invalid");
            }

        } catch (Exception e) {

            e.printStackTrace();

            response.sendRedirect("admin-login.jsp?error=failed");
        }
    }
}