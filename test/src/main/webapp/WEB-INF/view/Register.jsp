<%@ page contentType="text/html;charset=UTF-8"%>

<!DOCTYPE html>
<html>

<head>
<meta charset="UTF-8">
<title>Register</title>
</head>

<body>

<h1>Create Account</h1>

<form action="RegisterServlet" method="post">

    Username

    <input
        type="text"
        name="username"
        required>

    <br><br>

    Email

    <input
        type="email"
        name="email"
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
        value="Register">

</form>

</body>
</html>