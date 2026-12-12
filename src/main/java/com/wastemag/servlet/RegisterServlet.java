package com.wastemag.servlet;

import java.io.IOException;
import java.sql.SQLIntegrityConstraintViolationException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.wastemag.dao.UserDAO;
import com.wastemag.model.User;

// Maps the URL /register to this servlet
@WebServlet("/register")
public class RegisterServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    // Handles HTTP POST requests
    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        // Receive data from JSP form
        String name = request.getParameter("name");
        String email = request.getParameter("email");
        String phone = request.getParameter("phone");
        String address = request.getParameter("address");
        String password = request.getParameter("password");

        // Basic server-side validation
        if (name == null || name.trim().isEmpty()
                || email == null || email.trim().isEmpty()
                || phone == null || phone.trim().isEmpty()
                || address == null || address.trim().isEmpty()
                || password == null || password.trim().isEmpty()) {

            response.sendRedirect(
                request.getContextPath()
                + "/user-register.jsp?error=empty");

            return;
        }

        // Create model object and store form data
        User user = new User();

        user.setName(name.trim());
        user.setEmail(email.trim());
        user.setPhone(phone.trim());
        user.setAddress(address.trim());
        user.setPassword(password);

        // Create DAO object
        UserDAO dao = new UserDAO();

        try {

            // Call database registration method
            boolean success = dao.registerUser(user);

            if (success) {

                // Redirect browser after successful registration
                response.sendRedirect(
                    request.getContextPath()
                    + "/user-register.jsp?success=true");

            } else {

                response.sendRedirect(
                    request.getContextPath()
                    + "/user-register.jsp?error=failed");
            }

        } catch (SQLIntegrityConstraintViolationException e) {

            // Handles duplicate email constraint
            response.sendRedirect(
                request.getContextPath()
                + "/user-register.jsp?error=duplicate");

        } catch (Exception e) {

            // Display technical error in Eclipse console
            e.printStackTrace();

            response.sendRedirect(
                request.getContextPath()
                + "/user-register.jsp?error=failed");
        }
    }
}