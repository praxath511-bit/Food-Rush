<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
<head>
<title>Register</title>

<link
	href="https://fonts.googleapis.com/css2?family=Poppins:wght@300;400;500;600&display=swap"
	rel="stylesheet">

<style>
* {
	margin: 0;
	padding: 0;
	box-sizing: border-box;
	font-family: "Poppins", sans-serif;
}

body {
	height: 100vh;
	display: flex;
	justify-content: center;
	align-items: center;
	background: linear-gradient(135deg, #000000, #ffffff);
	overflow: hidden;
}

/* soft orange glow */
body::before {
	content: "";
	position: absolute;
	width: 500px;
	height: 500px;
	background: radial-gradient(circle, #ff7a18, transparent 70%);
	top: -150px;
	left: -150px;
	filter: blur(60px);
}

body::after {
	content: "";
	position: absolute;
	width: 450px;
	height: 450px;
	background: radial-gradient(circle, #ffb347, transparent 70%);
	bottom: -150px;
	right: -150px;
	filter: blur(60px);
}

/* glass card */
.container {
	position: relative;
	width: 380px;
	padding: 40px 35px;
	border-radius: 18px;
	background: rgba(0, 0, 0, 0.55);
	backdrop-filter: blur(18px);
	border: 1px solid rgba(255, 165, 0, 0.35);
	box-shadow: 0 20px 50px rgba(0, 0, 0, 0.7);
	color: white;
}

.container h2 {
	text-align: center;
	margin-bottom: 30px;
	font-weight: 600;
	letter-spacing: 1px;
	color: white;
}

/* input group */
.input-group {
	position: relative;
	margin-bottom: 20px;
}

.input-group input {
	width: 100%;
	padding: 14px 12px;
	border-radius: 10px;
	border: 1px solid rgba(255, 165, 0, 0.35);
	background: transparent;
	color: white;
	outline: none;
	transition: 0.3s;
}

.input-group label {
	position: absolute;
	left: 12px;
	top: 14px;
	color: white;
	font-size: 14px;
	pointer-events: none;
	transition: 0.3s;
}

.input-group input:focus+label, .input-group input:valid+label {
	top: -8px;
	left: 10px;
	font-size: 12px;
	background: rgba(158, 48, 48, 0.8);
	padding: 0 6px;
	color: #ff9f43;
}

.input-group input:focus {
	border-color: #ff9f43;
	box-shadow: 0 0 12px rgba(255, 159, 67, 0.6);
}

/* orange premium button */
button {
	width: 100%;
	padding: 14px;
	border: none;
	border-radius: 10px;
	background: linear-gradient(135deg, #ff7a18, #ffb347);
	color: white;
	font-weight: 600;
	letter-spacing: 0.5px;
	cursor: pointer;
	transition: 0.3s;
	margin-top: 10px;
}

button:hover {
	transform: translateY(-2px) scale(1.02);
	box-shadow: 0 10px 25px rgba(255, 159, 67, 0.6);
}

p {
	text-align: center;
	margin-top: 18px;
	font-size: 14px;
	color: white;
}

a {
	color: #ff9f43;
	text-decoration: none;
}

a:hover {
	text-shadow: 0 0 10px #ff9f43;
}
</style>
</head>

<body>

	<div class="container">
		<h2>Create Account</h2>

		<form action="RegisterServlet" method="post">

			<div class="input-group">
				<input type="text" name="name" required> <label>Full
					Name</label>
			</div>

			<div class="input-group">
				<input type="email" name="email" required> <label>Email</label>
			</div>

			<div class="input-group">
				<input type="password" name="password" required> <label>Password</label>
			</div>

			<div class="input-group">
				<input type="text" name="address" required> <label>Address</label>
			</div>

			<div class="input-group">
				<input type="text" name="phone" maxlength="10" pattern="[0-9]{10}"
					inputmode="numeric"
					oninput="this.value=this.value.replace(/[^0-9]/g,'')" required>
				<label>Phone Number</label>
			</div>

			<button type="submit">Register</button>
		</form>

		<p>
			Already have an account? <a href="login.jsp">Login</a>
		</p>
	</div>

</body>
</html>
