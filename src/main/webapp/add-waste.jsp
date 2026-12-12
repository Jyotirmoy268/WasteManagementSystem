<%@ page language="java"
    contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%
    // Only admin can access this page
    if (session.getAttribute("admin") == null) {

        response.sendRedirect("admin-login.jsp?error=unauthorized");
        return;
    }

    response.setHeader("Cache-Control", "no-store");
%>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Add Waste</title>

    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>

    <nav class="navbar">

        <h2>Waste Management System</h2>

        <div>
            <a href="admin-dashboard.jsp">Dashboard</a>
        </div>

    </nav>

    <div class="form-container">

        <h2>Add Waste Product</h2>

        <%
            String success = request.getParameter("success");
            String error = request.getParameter("error");

            if ("true".equals(success)) {
        %>

            <div class="success">
                Waste product added successfully!
            </div>

        <% } else if ("image".equals(error)) { %>

            <div class="error">
                Please select a valid image!
            </div>

        <% } else if ("invalid".equals(error)) { %>

            <div class="error">
                Invalid quantity or price!
            </div>

        <% } else if ("failed".equals(error)) { %>

            <div class="error">
                Failed to add waste product!
            </div>

        <% } %>

        <form action="add-waste"
              method="post"
              enctype="multipart/form-data">

            <label>Product Name</label>
            <input type="text" name="name"
                   maxlength="100" required>

            <label>Category</label>

            <select name="category" required>

                <option value="">Select Category</option>
                <option value="Plastic">Plastic</option>
                <option value="Paper">Paper</option>
                <option value="Metal">Metal</option>
                <option value="Glass">Glass</option>
                <option value="E-Waste">E-Waste</option>
                <option value="Other">Other</option>

            </select>

            <label>Description</label>
            <textarea name="description"
                      maxlength="255" rows="3"></textarea>

            <label>Quantity (kg)</label>
            <input type="number" name="quantity"
                   min="0.01" step="0.01" required>

            <label>Price per kg (Rs.)</label>
            <input type="number" name="price"
                   min="0.01" step="0.01" required>

            <label>Product Image</label>

            <input type="file" name="image"
                   accept="image/jpeg,image/png"
                   onchange="previewImage(event)" required>

            <img id="preview" class="image-preview"
                 alt="Product preview">

            <button type="submit" class="btn">
                Add Waste
            </button>

        </form>

    </div>

    <footer>
        Waste Management System | All Rights Reserved
    </footer>

    <script>

        // Display image before uploading
        function previewImage(event) {

            let image = document.getElementById("preview");

            image.src = URL.createObjectURL(
                event.target.files[0]);

            image.style.display = "block";
        }

    </script>

</body>
</html>