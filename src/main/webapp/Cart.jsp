<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page import="com.tapModel.Cart,com.tapModel.CartItem" %>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Your Cart</title>

<style>
*{
    margin:0;
    padding:0;
    box-sizing:border-box;
    font-family:"Segoe UI", Arial, sans-serif;
}

body{
    background: white;
    min-height:100vh;
}

/* HEADER */
.header{
    padding:40px 50px;
    background: linear-gradient(90deg, #ff512f, #f09819);
    color:white;
    display:flex;
    justify-content:space-between;
    align-items:center;
    box-shadow:0 10px 25px rgba(0,0,0,0.2);
}

.header h2{
    font-size:24px;
}

/* CART CONTAINER */
.cart-container{
    width:70%;
    margin:40px auto;
}

/* CART ITEM LAYOUT */
.cart-item{
    display:flex;
    justify-content:space-between;
    align-items:center;
    background: rgba(255, 230, 202, 0.95);
    padding:18px;
    margin-bottom:18px;
    box-shadow:0 15px 20px rgba(0,0,0,0.12);
    transition:0.3s;
}

.cart-item:hover{
    
    box-shadow:0 20px 35px rgba(0,0,0,0.18);
}

.cart-left{
    width:110%;
}

.cart-item h3{
    margin-bottom:8px;
    color:#333;
}

.cart-item p{
    margin:4px 0;
    font-size:14px;
    color:#555;
}

/* IMAGE RIGHT */
.cart-right img{
    width:110px;
    height:90px;
    object-fit:cover;
    border-radius:10px;
}

/* QUANTITY CONTROLS */
.quantity-controls{
    display:flex;
    align-items:center;
    gap:10px;
    margin-top:10px;
}

.quantity-controls button{
    width:34px;
    height:34px;
    background: linear-gradient(90deg, #ff512f, #f09819);
    border:none;
    border-radius:8px;
    color:white;
    font-size:18px;
    cursor:pointer;
}

.quantity-controls button:disabled{
    background:#bbb;
    cursor:not-allowed;
}

.quantity-number{
    font-size:18px;
    font-weight:bold;
}

/* REMOVE BUTTON */
.remove-btn{
    margin-top:12px;
    background:#ff4d4d;
    border:none;
    color:white;
    padding:8px 14px;
    border-radius:8px;
    cursor:pointer;
    font-size:13px;
}

/* EMPTY MESSAGE */
.empty-message{
    text-align:center;
    margin-top:50px;
    font-size:22px;
    color:#555;
    font-weight:bold;
}

/* GRAND TOTAL BOX */
.total-box{
    width:70%;
    margin:20px auto;
    background:white;
    padding:18px;
    box-shadow:0 10px 25px rgba(0,0,0,0.15);
    text-align:right;
}

.total-box h3{
    color:#ff512f;
    font-size:22px;
}

/* ACTION BUTTONS */
.action-buttons{
    width:70%;
    margin:30px auto;
    text-align:center;
}

.action-btn{
    padding:12px 26px;
    margin:8px;
    border:none;
    font-size:15px;
    font-weight:bold;
    cursor:pointer;
    transition:0.3s;
}

.add-more-btn{
    background:#333;
    color:white;
}

.add-more-btn:hover{
    background:#000;
}

.checkout-btn{
    background: linear-gradient(90deg, #ff512f, #f09819);
    color:white;
}

.checkout-btn:hover{
    transform:scale(1.05);
}
</style>
</head>

<body>

<!-- HEADER -->
<div class="header">
    <h2>🛒 Your Cart</h2>
    <a href="Home" style="color:white; text-decoration:none; font-weight:500;">Home</a>
</div>

<div class="cart-container">

<%
    Cart cart = (Cart) session.getAttribute("cart");
    Integer restaurantId = (Integer) session.getAttribute("oldRestauranId");
    double grandTotal = 0;
%>

<%
    if (cart != null && cart.getItems() != null && !cart.getItems().isEmpty()) {

        for (CartItem item : cart.getItems().values()) {
            grandTotal += item.getTotalPrice();
%>

    <div class="cart-item">

        <div class="cart-left">

            <h3><%= item.getName() %></h3>

            <p>Price: ₹ <%= item.getPrice() %></p>
            <p><b>Total: ₹ <%= item.getTotalPrice() %></b></p>

            <div class="quantity-controls">

                <!-- MINUS -->
                <form action="cart">
                    <input type="hidden" name="itemId" value="<%= item.getItemId() %>">
                    <input type="hidden" name="action" value="update">
                    <input type="hidden" name="restaurantId" value="<%= restaurantId%>">
                    <input type="hidden" name="quantity" value="<%= item.getQuantity() - 1 %>">
                    <button <% if (item.getQuantity() == 1) { %>disabled<% } %>>−</button>
                </form>

                <span class="quantity-number"><%= item.getQuantity() %></span>

                <!-- PLUS -->
                <form action="cart">
                    <input type="hidden" name="itemId" value="<%= item.getItemId() %>">
                    <input type="hidden" name="action" value="update">
                    <input type="hidden" name="restaurantId" value="<%= restaurantId%>">
                    <input type="hidden" name="quantity" value="<%= item.getQuantity() + 1 %>">
                    <button>+</button>
                </form>

            </div>

            <!-- REMOVE -->
            <form action="cart">
                <input type="hidden" name="itemId" value="<%= item.getItemId() %>">
                <input type="hidden" name="action" value="remove">
                <input type="hidden" name="restaurantId" value="<%= restaurantId%>">
                <button class="remove-btn">Remove</button>
            </form>

        </div>

        <!-- RIGHT SIDE FOOD IMAGE -->
        <div class="cart-right">

        <%
        String name = item.getName().toLowerCase();
        String imgUrl = "";

        if(name.contains("biryani")){
            imgUrl = "https://images.pexels.com/photos/1766841/pexels-photo-1766841.jpeg";
        }
        else if(name.contains("pizza")){
            imgUrl = "https://images.pexels.com/photos/825661/pexels-photo-825661.jpeg";
        }
        else if(name.contains("burger")){
            imgUrl = "https://images.pexels.com/photos/1639562/pexels-photo-1639562.jpeg";
        }
        else if(name.contains("rice") || name.contains("noodle")){
            imgUrl = "https://images.pexels.com/photos/723198/pexels-photo-723198.jpeg";
        }
        else if(name.contains("chicken")){
            imgUrl = "https://images.pexels.com/photos/616354/pexels-photo-616354.jpeg";
        }
        else{
            imgUrl = "https://images.pexels.com/photos/1640777/pexels-photo-1640777.jpeg";
        }
        %>

        <img src="<%= imgUrl %>" alt="Food Image">

        </div>

    </div>

<%
        }
    } else {
%>

    <p class="empty-message">Your cart is empty.</p>

<%
    }
%>

</div>

<!-- GRAND TOTAL -->
<% if (cart != null && cart.getItems() != null && !cart.getItems().isEmpty()) { %>

<div class="total-box">
    <h3>Grand Total: ₹ <%= grandTotal %></h3>
</div>

<% } %>

<div class="action-buttons">

    <form action="Menu" method="get" style="display:inline;">
        <input type="hidden" name="restaurantId" value="<%= restaurantId %>">
        <button class="action-btn add-more-btn">Add More Items</button>
    </form>

    <form action="Home" method="get" style="display:inline;">
        <button class="action-btn add-more-btn">Browse Restaurants</button>
    </form>

    <% if (cart != null && cart.getItems() != null && !cart.getItems().isEmpty()) { %>
        <form action="Checkout.jsp" method="get" style="display:inline;">
            <button class="action-btn checkout-btn">Proceed To Checkout</button>
        </form>
    <% } %>

</div>

</body>
</html>