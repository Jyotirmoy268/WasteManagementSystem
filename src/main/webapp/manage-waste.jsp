<%@ page language="java"
    contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%@ page import="java.util.List" %>
<%@ page import="com.wastemag.model.Waste" %>

<%
    // Check admin authentication
    if (session.getAttribute("admin") == null) {
        response.sendRedirect("admin-login.jsp?error=unauthorized");
        return;
    }

    response.setHeader("Cache-Control", "no-store");

    // Receive product list from ViewWasteServlet
    List<Waste> list =
        (List<Waste>) request.getAttribute("wasteList");

    if (list == null) {
        response.sendRedirect("manage-waste");
        return;
    }
%>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Manage Waste</title>

    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>

    <nav class="navbar">

        <h2>Manage Waste Products</h2>

        <div>
            <a href="admin-dashboard.jsp">Dashboard</a>
            <a href="add-waste.jsp">Add Waste</a>
        </div>

    </nav>

    <div class="table-wrapper">

        <h2>Available Waste Products</h2>

        <% if ("updated".equals(request.getParameter("success"))) { %>

            <div class="success">
                Product updated successfully!
            </div>

        <% } else if ("deleted".equals(request.getParameter("success"))) { %>

            <div class="success">
                Product deleted successfully!
            </div>

        <% } else if (request.getParameter("error") != null) { %>

            <div class="error">
                Operation failed!
            </div>

        <% } %>

        <table>

            <tr>
                <th>ID</th>
                <th>Image</th>
                <th>Name</th>
                <th>Category</th>
                <th>Quantity (kg)</th>
                <th>Price/kg (Rs.)</th>
                <th>Edit</th>
                <th>Delete</th>
            </tr>

            <% for (Waste waste : list) { %>

                <tr>

                    <td><%= waste.getWasteId() %></td>

                    <td>
                        <img class="product-image"
                             src="product-image?name=<%= waste.getImage() %>"
                             alt="Product image">
                    </td>

                    <td><%= waste.getName() %></td>

                    <td><%= waste.getCategory() %></td>

                    <td><%= waste.getQuantity() %></td>

                    <td><%= waste.getPrice() %></td>

                    <td>
                        <a class="btn"
                           href="edit-waste?id=<%= waste.getWasteId() %>">
                            Edit
                        </a>
                    </td>

                    <td>

                        <form action="delete-waste" method="post"
                              onsubmit="return confirm('Delete this product?')">

                            <input type="hidden" name="id"
                                   value="<%= waste.getWasteId() %>">

                            <button type="submit"
                                    class="btn delete-btn">
                                Delete
                            </button>

                        </form>

                    </td>

                </tr>

            <% } %>

            <% if (list.isEmpty()) { %>

                <tr>
                    <td colspan="8">No products available.</td>
                </tr>

            <% } %>

        </table>

    </div>

    <footer>
        Waste Management System | All Rights Reserved
    </footer>

</body>
</html>