<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page import="com.tapModel.Cart,com.tapModel.CartItem" %>

<!DOCTYPE html>
<html lang="en">
<head>
<meta charset="UTF-8">
<title>Checkout</title>

<style>
*{box-sizing:border-box;}

body{
    font-family:"Segoe UI", Arial, sans-serif;
    background:linear-gradient(135deg,#fdfbfb,#ebedee);
    margin:0;
}

/* NAVBAR */
.navbar{
    width:100%;
    background:#ffffff;
    box-shadow:0 4px 15px rgba(0,0,0,0.08);
    padding:25px 40px;
    font-size:22px;
    font-weight:700;
    color:#ff6d00;
}

/* MAIN LAYOUT */
.checkout-wrapper{
    width:90%;
    margin:40px auto;
    display:flex;
    gap:30px;
}

/* LEFT FORM */
.checkout-container{
    flex:2;
    background:white;
    padding:35px;
    border-radius:16px;
    box-shadow:0px 20px 40px rgba(0,0,0,0.12);
}

label{
    display:block;
    font-weight:600;
    margin-bottom:8px;
    color:#333;
}

textarea, select{
    width:100%;
    padding:14px;
    font-size:16px;
    border-radius:10px;
    border:1.5px solid #ccc;
    margin-bottom:25px;
}

textarea:focus, select:focus{
    outline:none;
    border-color:#ff6d00;
    box-shadow:0 0 0 3px rgba(255,109,0,0.15);
}

.place-order-btn{
    width:100%;
    background:linear-gradient(135deg,#28a745,#1f7e34);
    color:white;
    padding:16px;
    border:none;
    border-radius:14px;
    font-size:20px;
    font-weight:bold;
    cursor:pointer;
}

/* RIGHT SUMMARY */
.summary-box{
    flex:1;
    background:white;
    padding:25px;
    border-radius:16px;
    box-shadow:0px 20px 40px rgba(0,0,0,0.12);
    height:fit-content;
}

.summary-box h3{
    margin-bottom:15px;
}

.summary-item{
    display:flex;
    justify-content:space-between;
    margin:8px 0;
    font-size:15px;
}

.total{
    font-weight:bold;
    font-size:18px;
    margin-top:10px;
    border-top:1px solid #eee;
    padding-top:10px;
}

/* MOBILE */
@media(max-width:768px){
    .checkout-wrapper{
        flex-direction:column;
    }
}
</style>
</head>

<body>

<div class="navbar">Checkout</div>

<%
Cart cart = (Cart) session.getAttribute("cart");
double subtotal = 0;
double deliveryFee = 40;
%>

<div class="checkout-wrapper">

<!-- LEFT SIDE FORM -->
<div class="checkout-container">

<form action="placeOrder" method="post">

    <label>Delivery Address *</label>
    <textarea name="address" placeholder="Enter your full delivery address" required></textarea>

    <label>Payment Method *</label>
    <select name="paymentMethod" required>
        <option value="">-- Select Payment Method --</option>
        <option>Credit Card</option>
        <option>Debit Card</option>
        <option>UPI</option>
        <option>Cash On Delivery</option>
    </select>

    <button type="submit" class="place-order-btn">Place Order</button>

</form>

</div>

<!-- RIGHT SIDE SUMMARY -->
<div class="summary-box">

<h3>Order Summary</h3>

<%
if(cart != null && cart.getItems()!=null){
    for(CartItem item : cart.getItems().values()){
        subtotal += item.getTotalPrice();
%>

<div class="summary-item">
    <span><%=item.getName()%> × <%=item.getQuantity()%></span>
    <span>₹ <%=item.getTotalPrice()%></span>
</div>

<%
    }
}
%>

<div class="summary-item">
    <span>Subtotal</span>
    <span>₹ <%=subtotal%></span>
</div>

<div class="summary-item">
    <span>Delivery Fee</span>
    <span>₹ <%=deliveryFee%></span>
</div>

<div class="summary-item total">
    <span>Total</span>
    <span>₹ <%=subtotal + deliveryFee%></span>
</div>

</div>

</div>

</body>
</html>