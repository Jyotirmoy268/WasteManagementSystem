<%@ page language="java"
    contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%
    if (session.getAttribute("user") == null) {
        response.sendRedirect("user-login.jsp?error=unauthorized");
        return;
    }

    response.setHeader("Cache-Control", "no-store");

    if (request.getAttribute("waste") == null) {
        response.sendRedirect("browse-waste");
        return;
    }
%>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Buy Waste</title>

    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>

    <nav class="navbar">

        <h2>Purchase Waste Product</h2>

        <div>
            <a href="browse-waste">Browse Waste</a>
            <a href="user-dashboard.jsp">Dashboard</a>
        </div>

    </nav>

    <div class="form-container">

        <h2>${waste.name}</h2>

        <img src="product-image?name=${waste.image}"
             style="width:100%; height:200px; object-fit:contain;"
             alt="Product image">

        <p>Available: ${waste.quantity} kg</p>

        <p>Price: Rs. ${waste.price} / kg</p>

        <% if ("stock".equals(request.getParameter("error"))) { %>

            <div class="error">
                Invalid quantity or insufficient stock!
            </div>

        <% } %>

        <form action="buy-waste" method="post"
              onsubmit="return confirm('Confirm purchase?')">

            <input type="hidden" name="id"
                   value="${waste.wasteId}">

            <label>Enter Quantity (kg)</label>

            <input type="number"
                   name="quantity"
                   id="quantity"
                   min="0.01"
                   max="${waste.quantity}"
                   step="0.01"
                   oninput="calculatePrice()"
                   required>

            <div class="total-price">

                Total: Rs. <span id="total">0.00</span>

            </div>

            <button type="submit" class="btn">
                Confirm Purchase
            </button>

        </form>

    </div>

    <footer>
        Waste Management System | All Rights Reserved
    </footer>

    <script>

        function calculatePrice() {

            let price = ${waste.price};

            let quantity =
                document.getElementById("quantity").value;

            let total = price * quantity;

            document.getElementById("total").innerText =
                total.toFixed(2);
        }

    </script>

</body>
</html>