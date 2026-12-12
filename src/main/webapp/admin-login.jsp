<%@ page language="java"
    contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Admin Login</title>

    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>

    <nav class="navbar">

        <h2>Waste Management System</h2>

        <div>
            <a href="index.jsp">Home</a>
        </div>

    </nav>

    <div class="form-container">

        <h2>Admin Login</h2>

        <%-- Display error messages --%>

        <%
            String error = request.getParameter("error");

            if ("invalid".equals(error)) {
        %>

            <div class="error">
                Invalid username or password!
            </div>

        <% } else if ("unauthorized".equals(error)) { %>

            <div class="error">
                Please login as administrator!
            </div>

        <% } else if ("failed".equals(error)) { %>

            <div class="error">
                Login failed. Please try again.
            </div>

        <% } %>

        <%-- Send POST request to AdminLoginServlet --%>

        <form action="admin-login" method="post">

            <label>Username</label>
            <input type="text" name="username" required>

            <label>Password</label>
            <input type="password" name="password" required>

            <button type="submit" class="btn">
                Login
            </button>

        </form>

    </div>

    <footer>
        Waste Management System | All Rights Reserved
    </footer>

</body>
</html>