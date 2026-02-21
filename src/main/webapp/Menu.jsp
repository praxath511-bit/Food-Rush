<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ page import="java.util.List,com.tapModel.Menu"%>

<!DOCTYPE html>
<html lang="en">
<head>
<meta charset="UTF-8">
<title>FoodRush | Menu</title>

<style>
* {
	margin: 0;
	padding: 0;
	box-sizing: border-box;
	font-family: "Segoe UI", Arial, sans-serif;
}

body {
	background: white;
	min-height: 100vh;
}

/* HEADER */
.header {
	padding: 40px 50px;
	background: #fc8019;
	color: white;
	display: flex;
	justify-content: space-between;
	align-items: center;
	box-shadow: 0 10px 25px rgba(0,0,0,0.2);
}

.header h2 {
	font-size: 24px;
}

/* SEARCH */
.search-box input {
	width: 240px;
	padding: 8px 14px;
	border-radius: 20px;
	border: none;
	outline: none;
}

/* CONTAINER */
.container {
	padding: 40px 50px;
}

.container h3 {
	font-size: 22px;
	margin-bottom: 25px;
	color: #333;
}

/* GRID */
.food-grid {
	display: grid;
	grid-template-columns: repeat(4, 1fr);
	gap: 22px;
}

/* CARD */
.food-card {
	background:white;
	padding: 12px;
	box-shadow: 0 15px 20px rgba(0,0,0,0.12);
	transition: all 0.35s ease;
}

.food-card:hover {
	transform: translateY(-10px) scale(1.04);
	box-shadow: 0 25px 45px rgba(0,0,0,0.2);
}

.food-card img {
	width: 100%;
	height: 120px;
	object-fit: cover;
	border-radius: 12px;
}

.food-card h4 {
	margin: 8px 0 4px;
	font-size: 15px;
}

.food-card p {
	font-size: 12px;
	color: #666;
}

.price {
	margin: 6px 0;
	font-weight: bold;
	font-size: 14px;
	color: #ff512f;
}

/* BUTTON */
.food-card button {
	width: 100%;
	padding: 7px;
	border: none;
	background: linear-gradient(90deg, #ff512f, #f09819);
	color: white;
	font-size: 12px;
	cursor: pointer;
}
</style>
</head>

<body>

<!-- HEADER -->
<div class="header">
	<h2>FoodRush</h2>

	<div class="search-box">
		<input type="text" id="searchInput" placeholder="Search food..." onkeyup="searchFood()">
	</div>

	<div>
		<a href="Home" style="color:white; text-decoration:none; font-weight:500;">Home</a>
	</div>
</div>

<div class="container">
	<h3>🍽️ Menu Items</h3>

	<div class="food-grid" id="foodGrid">

	<%
	List<Menu> menuList = (List<Menu>) request.getAttribute("menus");

	if(menuList != null && !menuList.isEmpty()){
		for(Menu m : menuList){
	%>

	<div class="food-card">

		<%
String category = m.getCategory().toLowerCase();
String imgUrl = "";

if(category.contains("biryani")){
    imgUrl = "https://images.pexels.com/photos/1766841/pexels-photo-1766841.jpeg";
}
else if(category.contains("pizza")){
    imgUrl = "https://images.pexels.com/photos/825661/pexels-photo-825661.jpeg";
}
else if(category.contains("burger")){
    imgUrl = "https://images.pexels.com/photos/1639562/pexels-photo-1639562.jpeg";
}
else if(category.contains("noodle") || category.contains("fried rice")){
    imgUrl = "https://images.pexels.com/photos/723198/pexels-photo-723198.jpeg";
}
else if(category.contains("chicken")){
    imgUrl = "https://images.pexels.com/photos/616354/pexels-photo-616354.jpeg";
}
else if(category.contains("dessert") || category.contains("cake")){
    imgUrl = "https://images.pexels.com/photos/291528/pexels-photo-291528.jpeg";
}
else{
    imgUrl = "https://images.pexels.com/photos/1640777/pexels-photo-1640777.jpeg"; // default food
}
%>

<img src="<%=imgUrl%>" alt="Menu Image">

		<h4><%= m.getItemName() %></h4>
		<p><%= m.getCategory() %></p>

		<div class="price">₹ <%= m.getPrice() %></div>

		<form action="cart">
			<input type="hidden" name="restaurantId" value="<%= m.getRestaurantId() %>">
			<input type="hidden" name="menuId" value="<%= m.getMenuId() %>">
			<input type="hidden" name="quantity" value="1">
			<input type="hidden" name="action" value="add">
			<button type="submit">Add to Cart</button>
		</form>

	</div>

	<%
		}
	}else{
	%>
		<h3>No menu items found</h3>
	<%
	}
	%>

	</div>
</div>

<script>
function searchFood() {
	const input = document.getElementById("searchInput").value.toLowerCase();
	const cards = document.querySelectorAll(".food-card");

	cards.forEach(card => {
		const name = card.querySelector("h4").innerText.toLowerCase();
		const desc = card.querySelector("p").innerText.toLowerCase();

		if (name.includes(input) || desc.includes(input)) {
			card.style.display = "block";
		} else {
			card.style.display = input ? "none" : "block";
		}
	});
}
</script>

</body>
</html>