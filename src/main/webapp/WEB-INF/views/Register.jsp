<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>

<!DOCTYPE html>

<html>
<head>
<meta charset="UTF-8">
<title>Registration Form</title>

<style>
body {
	font-family: Arial;
}

input {
	width: 300px;
	height: 35px;
	margin: 5px;
}

button {
	width: 120px;
	height: 35px;
}
</style>

</head>
<body>

	<h2>Registration Form</h2>

	<form action="save" method="post">

		<input type="text" name="name" placeholder="Enter Name" required>
		<br> <input type="email" name="email" placeholder="Enter Email"
			required> <br> <input type="text" name="contact"
			placeholder="Enter Contact" required> <br>
		<br>

		<button type="submit">Register</button>
	</form>

</body>
</html>
