package com.wastemag.servlet;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.wastemag.dao.PurchaseDAO;
import com.wastemag.model.User;

@WebServlet("/my-purchases")
public class MyPurchasesServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        if (session == null ||
                session.getAttribute("user") == null) {

            response.sendRedirect("user-login.jsp?error=unauthorized");
            return;
        }

        User user = (User) session.getAttribute("user");

        try {

            PurchaseDAO dao = new PurchaseDAO();

            request.setAttribute("purchaseList",
                dao.getUserPurchases(user.getUserId()));

            request.getRequestDispatcher("my-purchases.jsp")
                   .forward(request, response);

        } catch (Exception e) {

            throw new ServletException(e);
        }
    }
}