package com.wastemag.servlet;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.wastemag.dao.UserDAO;
import com.wastemag.model.User;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        // Receive login credentials
        String email = request.getParameter("email");
        String password = request.getParameter("password");

        UserDAO dao = new UserDAO();

        try {

            User user = dao.loginUser(email, password);

            if (user != null) {

                // Remove old session, if present
                HttpSession oldSession = request.getSession(false);

                if (oldSession != null) {
                    oldSession.invalidate();
                }

                // Create a new session after successful login
                HttpSession session = request.getSession();

                // Store logged-in user information
                session.setAttribute("user", user);

                // Session expires after 30 minutes of inactivity, setMaxInactiveInterval() -> Sets session inactivity timeout in seconds.
                session.setMaxInactiveInterval(30 * 60);

                response.sendRedirect("user-dashboard.jsp");

            } else {

                response.sendRedirect("user-login.jsp?error=invalid");
            }

        } catch (Exception e) {

            e.printStackTrace();

            response.sendRedirect("user-login.jsp?error=failed");
        }
    }
}