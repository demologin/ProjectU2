<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="ru">
<head>
    <meta charset="UTF-8">
    <title>Квест — вопрос</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body class="container py-5">
<h2>Вопрос для <c:out value="${pageData.playerName}"/>:</h2>
<p class="lead"><c:out value="${pageData.questionText}"/></p>
<form action="game" method="post" class="row g-3">
    <input type="hidden" name="answer" value="left">
    <button type="submit" class="btn btn-outline-primary col-md-5">${pageData.leftOption}</button>
</form>
<form action="game" method="post" class="row g-3 mt-2">
    <input type="hidden" name="answer" value="right">
    <button type="submit" class="btn btn-outline-secondary col-md-5">${pageData.rightOption}</button>
</form>
</body>
</html>
