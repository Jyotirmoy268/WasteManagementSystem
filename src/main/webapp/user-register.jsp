<%@ page language="java"
    contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>User Registration</title>

    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>

    <nav class="navbar">

        <h2>Waste Management System</h2>

        <div>
            <a href="index.jsp">Home</a>
            <a href="user-login.jsp">Login</a>
        </div>

    </nav>

    <div class="form-container">

        <h2>User Registration</h2>

        <%-- Scriptlet: Check registration result --%>

        <%
            String success = request.getParameter("success");
            String error = request.getParameter("error");

            if ("true".equals(success)) {
        %>

            <div class="success">
                Registration successful!
            </div>

        <% } else if ("duplicate".equals(error)) { %>

            <div class="error">
                Email already registered!
            </div>

        <% } else if ("empty".equals(error)) { %>

            <div class="error">
                Please fill in all fields.
            </div>

        <% } else if ("failed".equals(error)) { %>

            <div class="error">
                Registration failed. Please try again.
            </div>

        <% } %>

        <%-- Form sends POST request to RegisterServlet --%>

        <form action="${pageContext.request.contextPath}/register"
              method="post">

            <label>Full Name</label>
            <input type="text" name="name"
                   maxlength="100" required>

            <label>Email</label>
            <input type="email" name="email"
                   maxlength="100" required>

            <label>Phone Number</label>
            <input type="tel" name="phone"
                   pattern="[0-9]{10}" required>

            <label>Address</label>
            <textarea name="address" rows="3"
                      maxlength="255" required></textarea>

            <label>Password</label>
            <input type="password" name="password"
                   maxlength="100" required>

            <button type="submit" class="btn">
                Register
            </button>

        </form>

        <p>
            Already registered?
            <a href="user-login.jsp">Login here</a>
        </p>

    </div>

    <footer>
        <p>Waste Management System | All Rights Reserved</p>
    </footer>

</body>
</html>