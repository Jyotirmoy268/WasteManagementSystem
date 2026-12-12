<%@ page language="java"
    contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%@ page import="java.util.List" %>
<%@ page import="com.wastemag.model.Waste" %>

<%
    if (session.getAttribute("user") == null) {
        response.sendRedirect("user-login.jsp?error=unauthorized");
        return;
    }

    response.setHeader("Cache-Control", "no-store");

    List<Waste> list =
        (List<Waste>) request.getAttribute("wasteList");

    if (list == null) {
        response.sendRedirect("browse-waste");
        return;
    }
%>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Browse Waste</title>

    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>

    <nav class="navbar">

        <h2>Available Waste Products</h2>

        <div>
            <a href="user-dashboard.jsp">Dashboard</a>
            <a href="my-purchases">My Purchases</a>
        </div>

    </nav>

    <div class="product-container">

        <% for (Waste waste : list) { %>

            <div class="product-card">

                <img src="product-image?name=<%= waste.getImage() %>"
                     alt="Product image">

                <h2><%= waste.getName() %></h2>

                <p>
                    Category: <%= waste.getCategory() %>
                </p>

                <p><%= waste.getDescription() %></p>

                <p>
                    Available: <%= waste.getQuantity() %> kg
                </p>

                <p>
                    <strong>
                        Rs. <%= waste.getPrice() %> / kg
                    </strong>
                </p>

                <% if (waste.getQuantity() > 0) { %>

                    <a class="btn"
                       href="buy-waste?id=<%= waste.getWasteId() %>">
                        Buy Now
                    </a>

                <% } else { %>

                    <p class="out-of-stock">
                        Out of Stock
                    </p>

                <% } %>

            </div>

        <% } %>

        <% if (list.isEmpty()) { %>

            <p>No waste products available.</p>

        <% } %>

    </div>

    <footer>
        Waste Management System | All Rights Reserved
    </footer>

</body>
</html>