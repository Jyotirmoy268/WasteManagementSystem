<%@ page language="java"
    contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%@ page import="java.util.List" %>
<%@ page import="com.wastemag.model.Purchase" %>

<%
    if (session.getAttribute("admin") == null) {
        response.sendRedirect("admin-login.jsp?error=unauthorized");
        return;
    }

    response.setHeader("Cache-Control", "no-store");

    List<Purchase> list =
        (List<Purchase>) request.getAttribute("purchaseList");

    if (list == null) {
        response.sendRedirect("admin-purchases");
        return;
    }
%>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Purchase Records</title>

    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>

    <nav class="navbar">

        <h2>Purchase Records</h2>

        <div>
            <a href="admin-dashboard.jsp">Dashboard</a>
            <a href="manage-waste">Manage Waste</a>
        </div>

    </nav>

    <div class="table-wrapper">

        <h2>All Purchase Records</h2>

        <table>

            <tr>
                <th>Purchase ID</th>
                <th>Customer</th>
                <th>Product</th>
                <th>Quantity (kg)</th>
                <th>Price/kg (Rs.)</th>
                <th>Total (Rs.)</th>
                <th>Purchase Date</th>
            </tr>

            <% for (Purchase p : list) { %>

                <tr>
                    <td><%= p.getPurchaseId() %></td>
                    <td><%= p.getUserName() %></td>
                    <td><%= p.getProductName() %></td>
                    <td><%= p.getQuantity() %></td>
                    <td><%= p.getPrice() %></td>
                    <td><%= p.getTotalPrice() %></td>
                    <td><%= p.getPurchaseDate() %></td>
                </tr>

            <% } %>

            <% if (list.isEmpty()) { %>

                <tr>
                    <td colspan="7">No purchases found.</td>
                </tr>

            <% } %>

        </table>

    </div>

    <footer>
        Waste Management System | All Rights Reserved
    </footer>

</body>
</html>