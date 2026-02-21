<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>

<%@ page import="java.util.List,com.tapModel.Restaurant,com.tapModel.User"%>

<!DOCTYPE html>
<html lang="en">
<head>
<meta charset="UTF-8">
<title>FoodRush | Home</title>

<style>
* {
	margin: 0;
	padding: 0;
	box-sizing: border-box;
	font-family: "Poppins", sans-serif;
}

body {
	background: #f5f5f7;
}

/* NAVBAR */
.navbar {
	background: #fc8019;
	padding: 40px 60px;
	display: flex;
	justify-content: space-between;
	align-items: center;
	color: white;
	box-shadow: 0 2px 12px rgba(0,0,0,0.15);
}

/* LOGO ANIMATION */
.logo {
	font-size: 26px;
	font-weight: 700;
	letter-spacing: 1px;
	position: relative;
	cursor: pointer;
	transition: transform 0.3s ease;
}

.logo:hover {
	transform: scale(1.08);
}

.logo::after {
	content: "";
	position: absolute;
	top: 0;
	left: -75%;
	width: 50%;
	height: 100%;
	background: rgba(255,255,255,0.4);
	transform: skewX(-25deg);
}

.logo:hover::after {
	animation: shine 0.8s forwards;
}

@keyframes shine {
	100% {
		left: 125%;
	}
}

.nav-links a {
	text-decoration: none;
	color: white;
	margin-left: 20px;
	font-weight: 500;
}

.userName {
	font-weight: 600;
	margin-right: 10px;
}

/* GRID → 4 columns */
.restaurants {
	padding: 70px;
	display: grid;
	grid-template-columns: repeat(4, 1fr);
	gap: 35px;
}

/* CARD → NO rounded corners */
.restaurant-card {
	background: white;
	overflow: hidden;
	transition: 0.3s ease;
	cursor: pointer;
	box-shadow: 0 2px 8px rgba(0,0,0,0.1);
	height: 100%;
}

.restaurant-card:hover {
	transform: translateY(-4px);
	box-shadow: 0 6px 18px rgba(0,0,0,0.15);
}

/* IMAGE */
.img-wrapper {
	position: relative;
}

.img-wrapper img {
	width: 100%;
	height: 170px;
	object-fit: cover;
	border-radius: 0;
}

/* RATING BADGE */
.rating-badge {
	position: absolute;
	bottom: .34px;
	left: .1px;
	background: #fff;
	padding: 4px 10px;
	font-size: 13px;
	font-weight: 600;
	color: #2e7d32;
	box-shadow: 0 2px 6px rgba(0,0,0,0.2);
}

/* DELIVERY TIME BADGE */
.etd-badge {
	position: absolute;
	bottom: .34px;
	right: .1px;
	background: rgba(0,0,0,0.7);
	color: white;
	padding: 4px 10px;
	font-size: 12px;
}

/* CONTENT */
.card-content {
	padding: 25px;
}

.name {
	font-size: 17px;
	font-weight: 600;
	margin-bottom: 5px;
}

.desc {
	font-size: 13px;
	color: #666;
	margin-bottom: 6px;
}

.address {
	font-size: 12px;
	color: #999;
}

.card-link {
	text-decoration: none;
	color: inherit;
}
</style>
</head>

<body>

<!-- NAVBAR -->
<div class="navbar">
	<div class="logo">FoodRush</div>

	<div class="nav-links">
		<%
		User user = (User) session.getAttribute("user");
		if (user == null) {
		%>
			<a href="login.jsp">Login</a>
			<a href="register.jsp">Register</a>
		<%
		} else {
		%>
			<span class="userName">Hi <%=user.getName()%></span>
			<a href="logout">Logout</a>
		<%
		}
		%>
	</div>
</div>

<!-- RESTAURANT LIST -->
<div class="restaurants">

<%
List<Restaurant> restaurants = (List<Restaurant>) request.getAttribute("restaurants");

if (restaurants != null && !restaurants.isEmpty()) {
	for (Restaurant r : restaurants) {
%>

<a href="Menu?restaurantId=<%=r.getRestaurantId()%>" class="card-link">
	<div class="restaurant-card">

		<div class="img-wrapper">
			<img src="<%=request.getContextPath()%>/images/<%=r.getImg()%>" alt="Restaurant Image">

			<div class="rating-badge">⭐ <%=r.getRating()%></div>
			<div class="etd-badge"><%=r.getETD()%></div>
		</div>

		<div class="card-content">
			<div class="name"><%=r.getRestaurantName()%></div>
			<div class="desc"><%=r.getDiscription()%></div>
			<div class="address"><%=r.getAddress()%></div>
		</div>

	</div>
</a>

<%
	}
} else {
%>
	<h2 style="padding: 40px;">No restaurants found</h2>
<%
}
%>

</div>

</body>
</html>




















