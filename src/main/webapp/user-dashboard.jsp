<%@ page language="java"
    contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%
    // Session validation: prevent unauthorized access
    if (session.getAttribute("user") == null) {

        response.sendRedirect("user-login.jsp?error=unauthorized");

        return;
    }

    // Prevent browser from caching protected pages
    response.setHeader("Cache-Control", "no-store");
%>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>User Dashboard</title>

    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>

    <nav class="navbar">

        <h2>User Dashboard</h2>

        <div>
            <a href="user-dashboard.jsp">Dashboard</a>
            <a href="index.jsp">Home</a>
        </div>

    </nav>

    <section class="hero">

        <h1>Welcome to User Dashboard</h1>

        <p>Browse and purchase recyclable waste materials.</p>

        <%-- POST request to LogoutServlet --%>

        <form action="logout" method="post">
            <button type="submit" class="btn">
                Logout
            </button>
        </form>

    </section>

    <section class="features">

    <div class="feature-card">
        <h2>Browse Waste</h2>
        <p>View available waste materials.</p>
        <a href="browse-waste" class="btn">
            Browse Waste
        </a>
    </div>

    <div class="feature-card">
        <h2>My Purchases</h2>
        <p>View your purchase history.</p>
        <a href="my-purchases" class="btn">
            My Purchases
        </a>
    </div>

</section>

    <footer>
        Waste Management System | All Rights Reserved
    </footer>

</body>
</html>