<%@ page contentType="text/html;charset=UTF-8"%>

<!DOCTYPE html>
<html>

<head>
<meta charset="UTF-8">
<title>Login</title>
</head>

<body>

<h1>Login</h1>

<form action="LoginServlet" method="post">

    Username

    <input
        type="text"
        name="username"
        required>

    <br><br>

    Password

    <input
        type="password"
        name="password"
        required>

    <br><br>

    <input
        type="submit"
        value="Login">

</form>

<br>

<a href="RegisterServlet">
Create Account
</a>

</body>
</html>