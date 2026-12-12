package com.wastemag.servlet;

import java.io.IOException;
import java.io.File;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.wastemag.dao.WasteDAO;
import com.wastemag.model.Waste;

@WebServlet("/delete-waste")
public class DeleteWasteServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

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

        try {

            int id = Integer.parseInt(request.getParameter("id"));

            WasteDAO dao = new WasteDAO();

            // Retrieve product before deleting
            Waste waste = dao.getWasteById(id);

            if (waste != null && dao.deleteWaste(id)) {

                // Locate saved product image
                File folder = new File(
                    System.getProperty("user.home"),
                    "wastmag-uploads");

                File image = new File(folder, waste.getImage());

                // Delete image from storage
                image.delete();

                response.sendRedirect("manage-waste?success=deleted");

            } else {

                response.sendRedirect("manage-waste?error=failed");
            }

        } catch (Exception e) {

            e.printStackTrace();

            response.sendRedirect("manage-waste?error=failed");
        }
    }
}