<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>

<%
// Authorization: only admin can access this page
if (session.getAttribute("admin") == null) {

	response.sendRedirect("admin-login.jsp?error=unauthorized");

	return;
}

// Prevent caching of protected page
response.setHeader("Cache-Control", "no-store");
%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Admin Dashboard</title>

<link rel="stylesheet"
	href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>

	<nav class="navbar">

		<h2>Admin Dashboard</h2>

		<div>
			<a href="admin-dashboard.jsp">Dashboard</a> <a href="index.jsp">Home</a>
		</div>

	</nav>

	<section class="hero">

		<h1>Welcome, Administrator</h1>

		<p>Manage waste materials and purchase records.</p>

		<%-- Reuse existing LogoutServlet --%>

		<form action="logout" method="post">

			<button type="submit" class="btn">Logout</button>

		</form>

	</section>

	<section class="features">

		<div class="feature-card">
			<h2>Add Waste</h2>
			<p>Add new recyclable waste materials.</p>
			<a href="add-waste.jsp" class="btn"> Add Waste </a>
		</div>

		<div class="feature-card">
			<h2>Manage Waste</h2>
			<p>View, update and delete waste materials.</p>
			<a href="manage-waste" class="btn"> Manage Waste </a>
		</div>

		<div class="feature-card">
			<h2>Purchase Records</h2>
			<p>View waste purchases made by users.</p>
			<a href="admin-purchases" class="btn"> View Purchases </a>
		</div>

	</section>

	<footer> Waste Management System | All Rights Reserved </footer>

</body>
</html>