package com.wastemag.servlet;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.wastemag.dao.WasteDAO;
import com.wastemag.model.Waste;

@WebServlet("/edit-waste")
public class EditWasteServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    // Display existing product information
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

            int id = Integer.parseInt(request.getParameter("id"));

            WasteDAO dao = new WasteDAO();

            Waste waste = dao.getWasteById(id);

            if (waste == null) {
                response.sendRedirect("manage-waste?error=notfound");
                return;
            }

            request.setAttribute("waste", waste);

            request.getRequestDispatcher("edit-waste.jsp")
                   .forward(request, response);

        } catch (Exception e) {

            throw new ServletException(e);
        }
    }

    // Update product information
    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        if (session == null ||
                session.getAttribute("admin") == null) {

            response.sendRedirect("admin-login.jsp?error=unauthorized");
            return;
        }

        request.setCharacterEncoding("UTF-8");

        try {

            Waste waste = new Waste();

            waste.setWasteId(
                Integer.parseInt(request.getParameter("id")));

            waste.setName(request.getParameter("name"));

            waste.setCategory(request.getParameter("category"));

            waste.setDescription(request.getParameter("description"));

            waste.setQuantity(
                Double.parseDouble(request.getParameter("quantity")));

            waste.setPrice(
                Double.parseDouble(request.getParameter("price")));

            // Validate quantity and price
            if (!Double.isFinite(waste.getQuantity()) ||
                    !Double.isFinite(waste.getPrice()) ||
                    waste.getQuantity() < 0 ||
                    waste.getPrice() <= 0) {

                response.sendRedirect("manage-waste?error=invalid");
                return;
            }

            WasteDAO dao = new WasteDAO();

            if (dao.updateWaste(waste)) {

                response.sendRedirect("manage-waste?success=updated");

            } else {

                response.sendRedirect("manage-waste?error=failed");
            }

        } catch (Exception e) {

            e.printStackTrace();

            response.sendRedirect("manage-waste?error=failed");
        }
    }
}