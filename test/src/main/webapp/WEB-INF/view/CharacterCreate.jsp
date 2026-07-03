<%@ page contentType="text/html;charset=UTF-8" %>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Character Creation</title>
</head>

<body>

<h1>Character Creation</h1>

<form action="CharacterCreateServlet" method="post">

    <h3>Race</h3>

    <input type="text" value="Human" readonly>

    <input type="hidden" name="race" value="Human">

    <br><br>

    <label>Name</label><br>

    <input
        type="text"
        name="characterName"
        maxlength="20"
        required>

    <br><br>

    <label>Gender</label><br>

    <input
        type="radio"
        name="gender"
        value="Male"
        required>

    Male

    <input
        type="radio"
        name="gender"
        value="Female">

    Female

    <br><br>

    <input
        type="submit"
        value="Create Character">

</form>

</body>
</html>