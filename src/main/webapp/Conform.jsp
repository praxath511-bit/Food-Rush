<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%
    String orderId = (String) request.getAttribute("orderId");
    if(orderId == null) orderId = request.getParameter("orderId");
    if(orderId == null) orderId = "#123456";
%>
<!DOCTYPE html>
<html lang="en">
<head>
<meta charset="UTF-8">
<title>Order Confirmed</title>
<meta name="viewport" content="width=device-width, initial-scale=1.0">

<style>
*{
    margin:0;
    padding:0;
    box-sizing:border-box;
    font-family:"Segoe UI", Arial, sans-serif;
}

body{
    height:100vh;
    display:flex;
    justify-content:center;
    align-items:center;
    background:linear-gradient(135deg,#fdfbfb,#ebedee);
}

/* Card */
.card{
    background:#ffffff;
    width:380px;
    padding:45px 35px;
    border-radius:22px;
    text-align:center;
    box-shadow:0 20px 40px rgba(0,0,0,0.15);
    animation:fadeUp .6s ease;
}

/* Success Icon */
.check-circle{
    width:90px;
    height:90px;
    margin:0 auto 20px;
    background:#28a745;
    color:white;
    border-radius:50%;
    display:flex;
    justify-content:center;
    align-items:center;
    font-size:42px;
}

/* Heading */
h1{
    font-size:26px;
    color:#333;
    margin-bottom:10px;
}

/* Text */
p{
    font-size:15px;
    color:#555;
    margin-bottom:20px;
    line-height:22px;
}

/* Order ID */
.order-id{
    display:inline-block;
    padding:8px 14px;
    background:#f5f5f5;
    border-radius:10px;
    font-size:14px;
    margin-bottom:25px;
    border-left:4px solid #fc8019;
}

/* Buttons */
.btn-group{
    display:flex;
    gap:12px;
    justify-content:center;
    flex-wrap:wrap;
}

.btn{
    padding:12px 22px;
    border-radius:12px;
    font-size:14px;
    border:none;
    cursor:pointer;
    transition:.2s;
}

/* Home */
.btn-home{
    background:#fc8019;
    color:white;
    font-weight:bold;
}
.btn-home:hover{
    background:#ff9a3d;
}

/* Orders */
.btn-orders{
    background:white;
    color:#fc8019;
    border:1px solid #fc8019;
}
.btn-orders:hover{
    background:#fc8019;
    color:white;
}

/* Footer text */
.small{
    margin-top:18px;
    font-size:12px;
    color:#777;
}

/* Animation */
@keyframes fadeUp{
    from{opacity:0;transform:translateY(20px);}
    to{opacity:1;transform:translateY(0);}
}
</style>
</head>

<body>

<div class="card">

    <div class="check-circle">✓</div>

    <h1>Order Confirmed!</h1>
    <p>Your food is being prepared 🍽<br>
       We’ll notify you once it’s on the way.</p>

    <div class="order-id">
        Order ID: <strong><%= orderId %></strong>
    </div>

    <div class="btn-group">
        <form action="home" method="get">
            <button class="btn btn-home">🏠 Home</button>
        </form>

        <form action="MyOrdersServlet" method="get">
            <button class="btn btn-orders">📦 My Orders</button>
        </form>
    </div>

    <div class="small">Thank you for ordering with us ❤️</div>

</div>

</body>
</html>
