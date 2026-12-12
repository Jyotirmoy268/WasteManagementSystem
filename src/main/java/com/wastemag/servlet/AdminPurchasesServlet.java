package com.wastemag.servlet;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.wastemag.dao.PurchaseDAO;

@WebServlet("/admin-purchases")
public class AdminPurchasesServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        if (session == null ||
                session.getAttribute("admin") == null) {

            response.sendRedirect("admin-login.jsp?error=unauthorized");
            return;
        }

        try {

            PurchaseDAO dao = new PurchaseDAO();

            request.setAttribute("purchaseList",
                                 dao.getAllPurchases());

            request.getRequestDispatcher("admin-purchases.jsp")
                   .forward(request, response);

        } catch (Exception e) {

            throw new ServletException(e);
        }
    }
}