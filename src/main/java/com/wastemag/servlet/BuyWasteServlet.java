package com.wastemag.servlet;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.wastemag.dao.WasteDAO;
import com.wastemag.dao.PurchaseDAO;
import com.wastemag.model.Waste;
import com.wastemag.model.User;

@WebServlet("/buy-waste")
public class BuyWasteServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    // Display purchase page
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

        try {

            int id = Integer.parseInt(request.getParameter("id"));

            WasteDAO dao = new WasteDAO();

            Waste waste = dao.getWasteById(id);

            if (waste == null || waste.getQuantity() <= 0) {

                response.sendRedirect("browse-waste");
                return;
            }

            request.setAttribute("waste", waste);

            request.getRequestDispatcher("buy-waste.jsp")
                   .forward(request, response);

        } catch (Exception e) {

            throw new ServletException(e);
        }
    }

    // Process purchase
    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        if (session == null ||
                session.getAttribute("user") == null) {

            response.sendRedirect("user-login.jsp?error=unauthorized");
            return;
        }

        // Retrieve logged-in user
        User user = (User) session.getAttribute("user");

        try {

            int wasteId =
                Integer.parseInt(request.getParameter("id"));

            double quantity =
                Double.parseDouble(request.getParameter("quantity"));

            PurchaseDAO dao = new PurchaseDAO();

            boolean success = dao.buyWaste(
                user.getUserId(), wasteId, quantity);

            if (success) {

                response.sendRedirect("my-purchases?success=true");

            } else {

                response.sendRedirect(
                    "buy-waste?id=" + wasteId + "&error=stock");
            }

        } catch (Exception e) {

            e.printStackTrace();

            response.sendRedirect("my-purchases?error=failed");
        }
    }
}