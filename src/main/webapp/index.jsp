<%@ page language="java"
    contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <meta name="viewport"
          content="width=device-width, initial-scale=1.0">

    <title>Waste Management System</title>

    <%-- Context path provides the application root URL --%>
    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/css/style.css">

</head>
<body>

    <!-- Navigation Bar -->
    <nav class="navbar">

        <h2>Waste Management System</h2>

        <div>
            <a href="index.jsp">Home</a>
            <a href="admin-login.jsp">Admin Login</a>
            <a href="user-login.jsp">User Login</a>
            <a href="user-register.jsp">Register</a>
        </div>

    </nav>

    <!-- Main Welcome Section -->
    <section class="hero">

        <h1>Online Waste Management System</h1>

        <p>
            Buy recyclable waste materials and contribute
            to a cleaner environment.
        </p>

        <a href="user-register.jsp" class="btn">
            Get Started
        </a>

        <a href="user-login.jsp" class="btn">
            Login
        </a>

    </section>

    <!-- Project Features -->
    <section class="features">

        <div class="feature-card">
            <h2>Waste Management</h2>
            <p>
                Manage different types of waste materials
                through an online platform.
            </p>
        </div>

        <div class="feature-card">
            <h2>Buy Waste</h2>
            <p>
                Browse and purchase available recyclable
                waste materials.
            </p>
        </div>

        <div class="feature-card">
            <h2>Eco-Friendly</h2>
            <p>
                Promote recycling and reduce environmental
                pollution.
            </p>
        </div>

    </section>

    <!-- Footer -->
    <footer>
        <p>Waste Management System | All Rights Reserved</p>
    </footer>

</body>
</html>