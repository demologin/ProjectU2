<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="ru">
<head>
    <meta charset="UTF-8">
    <title>Добро пожаловать в квест</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body class="container py-5">
<h2>Добро пожаловать в текстовый квест!</h2>
<p>Вы — отважный путешественник, который забрел в таинственный лес. Перед вами развилка дорог.</p>
<form action="start" method="post" class="row g-3">
    <div class="col-md-6">
        <label class="form-label">Введите ваше имя:</label>
        <input type="text" name="playerName" class="form-control" required minlength="1" placeholder="Имя игрока">
    </div>
    <div class="col-12">
        <button type="submit" class="btn btn-primary">Начать игру</button>
    </div>
</form>
</body>
</html>
