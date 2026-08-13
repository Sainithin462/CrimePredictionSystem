<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
<head>

    <meta charset="UTF-8">

    <title>Crime Prediction Result</title>

    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/style.css">

</head>

<body>

    <div class="container">

        <h2>Crime Prediction Result</h2>

        <p>Total Cases: <b>${cases}</b></p>

        <p>Prediction: <b>${result}</b></p>

        <br>

        <a href="index.html">
            <button>Go Back</button>
        </a>

    </div>

</body>
</html>