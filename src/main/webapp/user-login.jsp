<%@ page language="java"
    contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>User Login</title>

    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>

    <nav class="navbar">
        <h2>Waste Management System</h2>

        <div>
            <a href="index.jsp">Home</a>
            <a href="user-register.jsp">Register</a>
        </div>
    </nav>

    <div class="form-container">

        <h2>User Login</h2>

        <%-- Display login error messages --%>

        <%
            String error = request.getParameter("error");

            if ("invalid".equals(error)) {
        %>

            <div class="error">
                Invalid email or password!
            </div>

        <% } else if ("failed".equals(error)) { %>

            <div class="error">
                Login failed. Please try again.
            </div>

        <% } else if ("unauthorized".equals(error)) { %>

            <div class="error">
                Please login first!
            </div>

        <% } %>

        <%-- Submit credentials to LoginServlet --%>

        <form action="login" method="post">

            <label>Email</label>
            <input type="email" name="email" required>

            <label>Password</label>
            <input type="password" name="password" required>

            <button type="submit" class="btn">
                Login
            </button>

        </form>

        <p>
            New user?
            <a href="user-register.jsp">Register here</a>
        </p>

    </div>

    <footer>
        Waste Management System | All Rights Reserved
    </footer>

</body>
</html>