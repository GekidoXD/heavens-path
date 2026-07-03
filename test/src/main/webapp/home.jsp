<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html lang="en">

<head>

<meta charset="UTF-8">

<title>Heaven's Path</title>

<link rel="stylesheet"
href="<%=request.getContextPath()%>/css/home.css">

<link rel="preconnect" href="https://fonts.googleapis.com">
<link rel="preconnect" href="https://fonts.gstatic.com" crossorigin>

<link href="https://fonts.googleapis.com/css2?family=Cinzel:wght@400;600;700&family=Cormorant+Garamond:wght@300;400;600&display=swap"
rel="stylesheet">

</head>

<body>

<nav>

    <div class="logo">
        ☯ Heaven's Path
    </div>

    <ul>

        <li><a href="#">Home</a></li>

        <li><a href="#">World</a></li>

        <li><a href="#">Cultivation</a></li>

        <li><a href="#">Characters</a></li>

        <li><a href="#">Library</a></li>

        <li><a href="LoginServlet">Login</a></li>

    </ul>

</nav>


<section class="hero">

    <div class="overlay"></div>

    <div class="hero-content">

        <h1>
            THE HEAVENLY DAO
        </h1>

        <p>
            Thousands seek immortality.<br>
            Few survive the path.
        </p>

<a href="CharacterCreateServlet" class="begin-button">
    Begin Journey
</a>

    </div>

    <div class="scroll">

        Scroll ↓

    </div>

</section>

<script src="https://cdnjs.cloudflare.com/ajax/libs/three.js/r128/three.min.js"></script>
<script src="<%=request.getContextPath()%>/js/home.js"></script>
</body>
</html>