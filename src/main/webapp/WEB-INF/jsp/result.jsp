<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="ru">
<head>
    <meta charset="UTF-8">
    <title>Результат квеста</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body class="container py-5">
<div class="alert alert-${pageData.isWin ? 'success' : 'danger'}">
    <h2><c:out value="${pageData.playerName}"/>, игра окончена!</h2>
    <p><c:out value="${pageData.resultText}"/></p>
</div>
<p>Вы сыграли игр: <c:out value="${pageData.gamesPlayed}"/></p>
<form action="restart" method="post">
    <button type="submit" class="btn btn-success">Начать заново</button>
</form>
<a href="start" class="btn btn-link">Сменить игрока</a>
</body>
</html>
