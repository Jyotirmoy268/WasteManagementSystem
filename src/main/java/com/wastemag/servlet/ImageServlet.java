package com.wastemag.servlet;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/product-image")
public class ImageServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        String fileName = request.getParameter("name");

        // Allow only generated PNG filenames
        if (fileName == null ||
                !fileName.matches("[a-f0-9-]{36}\\.png")) {

            response.sendError(404);
            return;
        }

        File folder = new File(
                System.getProperty("user.home"),
                "wastmag-uploads");

        File image = new File(folder, fileName);

        if (image.isFile()) {

            response.setContentType("image/png");

            // Send image to browser
            Files.copy(image.toPath(),
                       response.getOutputStream());

        } else {

            response.sendError(404);
        }
    }
}