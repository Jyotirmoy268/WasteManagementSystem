<%@ page language="java"
    contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%@ page import="java.util.List" %>
<%@ page import="com.wastemag.model.Purchase" %>

<%
    if (session.getAttribute("user") == null) {
        response.sendRedirect("user-login.jsp?error=unauthorized");
        return;
    }

    response.setHeader("Cache-Control", "no-store");

    List<Purchase> list =
        (List<Purchase>) request.getAttribute("purchaseList");

    if (list == null) {
        response.sendRedirect("my-purchases");
        return;
    }
%>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>My Purchases</title>

    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>

    <nav class="navbar">

        <h2>My Purchases</h2>

        <div>
            <a href="user-dashboard.jsp">Dashboard</a>
            <a href="browse-waste">Browse Waste</a>
        </div>

    </nav>

    <div class="table-wrapper">

        <h2>Purchase History</h2>

        <% if ("true".equals(request.getParameter("success"))) { %>

            <div class="success">
                Purchase successful!
            </div>

        <% } else if (request.getParameter("error") != null) { %>

            <div class="error">
                Purchase failed!
            </div>

        <% } %>

        <table>

            <tr>
                <th>Purchase ID</th>
                <th>Product</th>
                <th>Quantity (kg)</th>
                <th>Price/kg (Rs.)</th>
                <th>Total (Rs.)</th>
                <th>Purchase Date</th>
            </tr>

            <% for (Purchase p : list) { %>

                <tr>
                    <td><%= p.getPurchaseId() %></td>
                    <td><%= p.getProductName() %></td>
                    <td><%= p.getQuantity() %></td>
                    <td><%= p.getPrice() %></td>
                    <td><%= p.getTotalPrice() %></td>
                    <td><%= p.getPurchaseDate() %></td>
                </tr>

            <% } %>

            <% if (list.isEmpty()) { %>

                <tr>
                    <td colspan="6">No purchases found.</td>
                </tr>

            <% } %>

        </table>

    </div>

    <footer>
        Waste Management System | All Rights Reserved
    </footer>

</body>
</html>