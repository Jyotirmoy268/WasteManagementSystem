<%@ page language="java"
    contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%@ page import="com.wastemag.model.Waste" %>

<%
    if (session.getAttribute("admin") == null) {
        response.sendRedirect("admin-login.jsp?error=unauthorized");
        return;
    }

    response.setHeader("Cache-Control", "no-store");

    Waste waste = (Waste) request.getAttribute("waste");

    if (waste == null) {
        response.sendRedirect("manage-waste");
        return;
    }
%>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Edit Waste</title>

    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>

    <nav class="navbar">

        <h2>Edit Waste Product</h2>

        <div>
            <a href="manage-waste">Manage Waste</a>
            <a href="admin-dashboard.jsp">Dashboard</a>
        </div>

    </nav>

    <div class="form-container">

        <h2>Update Product</h2>

        <form action="edit-waste" method="post">

            <%-- Hidden product ID --%>

            <input type="hidden" name="id"
                   value="${waste.wasteId}">

            <label>Current Product Image</label>

            <img src="product-image?name=${waste.image}"
                 class="product-image"
                 alt="Product image">

            <label>Product Name</label>

            <input type="text" name="name"
                   value="${waste.name}"
                   maxlength="100" required>

            <label>Category</label>

            <input type="text" name="category"
                   value="${waste.category}"
                   maxlength="100" required>

            <label>Description</label>

            <textarea name="description"
                      maxlength="255"
                      rows="3">${waste.description}</textarea>

            <label>Quantity (kg)</label>

            <input type="number" name="quantity"
                   value="${waste.quantity}"
                   min="0" step="0.01" required>

            <label>Price per kg (Rs.)</label>

            <input type="number" name="price"
                   value="${waste.price}"
                   min="0.01" step="0.01" required>

            <button type="submit" class="btn">
                Update Product
            </button>

        </form>

    </div>

    <footer>
        Waste Management System | All Rights Reserved
    </footer>

</body>
</html>