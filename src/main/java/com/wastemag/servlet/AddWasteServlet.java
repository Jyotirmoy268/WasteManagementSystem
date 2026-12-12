package com.wastemag.servlet;

import java.io.IOException;
import java.io.File;
import java.util.UUID;
import java.awt.image.BufferedImage;
import javax.imageio.ImageIO;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.annotation.MultipartConfig;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import javax.servlet.http.Part;

import com.wastemag.dao.WasteDAO;
import com.wastemag.model.Waste;

@WebServlet("/add-waste")
@MultipartConfig(
    maxFileSize = 5 * 1024 * 1024,
    maxRequestSize = 6 * 1024 * 1024
)
public class AddWasteServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        // Only admin can add waste
        HttpSession session = request.getSession(false);

        if (session == null ||
                session.getAttribute("admin") == null) {

            response.sendRedirect("admin-login.jsp?error=unauthorized");
            return;
        }

        request.setCharacterEncoding("UTF-8");

        File imageFile = null;

        try {

            // Receive product information
            String name = request.getParameter("name");
            String category = request.getParameter("category");
            String description = request.getParameter("description");

            double quantity = Double.parseDouble(
                    request.getParameter("quantity"));

            double price = Double.parseDouble(
                    request.getParameter("price"));

            // Validate quantity and price
            if (!Double.isFinite(quantity) ||
                    !Double.isFinite(price) ||
                    quantity <= 0 || price <= 0) {

                response.sendRedirect("add-waste.jsp?error=invalid");
                return;
            }

            // Receive uploaded image
            Part imagePart = request.getPart("image");

            // Read and validate image
            BufferedImage image = ImageIO.read(
                    imagePart.getInputStream());

            if (image == null) {
                response.sendRedirect("add-waste.jsp?error=image");
                return;
            }

            // Generate unique image filename
            String fileName = UUID.randomUUID() + ".png";

            // Create upload folder automatically
            File folder = new File(
                    System.getProperty("user.home"),
                    "wastmag-uploads");

            folder.mkdirs();

            // Save image in upload folder
            imageFile = new File(folder, fileName);

            ImageIO.write(image, "png", imageFile);

            // Store information in model object
            Waste waste = new Waste();

            waste.setName(name);
            waste.setCategory(category);
            waste.setDescription(description);
            waste.setQuantity(quantity);
            waste.setPrice(price);
            waste.setImage(fileName);

            WasteDAO dao = new WasteDAO();

            if (dao.addWaste(waste)) {

                response.sendRedirect("add-waste.jsp?success=true");

            } else {

                imageFile.delete();

                response.sendRedirect("add-waste.jsp?error=failed");
            }

        } catch (Exception e) {

            if (imageFile != null) {
                imageFile.delete();
            }

            e.printStackTrace();

            response.sendRedirect("add-waste.jsp?error=failed");
        }
    }
}