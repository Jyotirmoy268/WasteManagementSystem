package com.wastemag.servlet;

import java.io.IOException;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.wastemag.dao.WasteDAO;
import com.wastemag.model.Waste;

@WebServlet("/manage-waste")
public class ViewWasteServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        // Only admin can manage waste
        if (session == null ||
                session.getAttribute("admin") == null) {

            response.sendRedirect("admin-login.jsp?error=unauthorized");
            return;
        }

        try {

            WasteDAO dao = new WasteDAO();

            List<Waste> list = dao.getAllWaste();

            // Send product list to JSP
            request.setAttribute("wasteList", list);

            request.getRequestDispatcher("manage-waste.jsp")
                   .forward(request, response);

        } catch (Exception e) {

            throw new ServletException(e);
        }
    }
}