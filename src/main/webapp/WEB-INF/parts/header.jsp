<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="com.javarush.quest.config.constant.Schema.Url" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%--@elvariable id="user" type="com.javarush.quest.entity.User"--%>

<!DOCTYPE html>
<html data-bs-theme="dark" lang="ru">
<head>
    <meta charset="utf-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0, shrink-to-fit=no">
    <title>Quest App</title>
    <link rel="icon" type="image/png" sizes="32x32" href="<c:url value="/assets/img/favicon.png"/>">
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.9/dist/css/bootstrap.min.css">
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.13.2/font/bootstrap-icons.min.css">
    <link rel="stylesheet" href="<c:url value="/assets/css/styles.css"/>">
</head>

<body class="d-flex min-vh-100 flex-column">
<header class="sticky-top">
    <nav class="navbar navbar-expand-md bg-body-tertiary bg-gradient py-3">
        <div class="container">
            <a class="navbar-brand d-flex align-items-center" href="<c:url value="${Url.HOME}"/>">
                <span class="bs-icon-sm bs-icon-rounded bs-icon-primary d-flex
                             justify-content-center align-items-center me-2 bs-icon">
                    <i class="bi bi-star-fill"></i>
                </span>
                <span>Quest App</span>
            </a>
            <button class="navbar-toggler" data-bs-toggle="collapse" data-bs-target="#navcol-2">
                <span class="visually-hidden">Toggle navigation</span>
                <span class="navbar-toggler-icon"></span>
            </button>
            <div class="collapse navbar-collapse" id="navcol-2">
                <c:choose>
                    <c:when test="${empty user}">
                        <ul class="navbar-nav ms-auto">
                            <li class="nav-item">
                                <a class="nav-link"
                                   href="<c:url value="${Url.SIGNUP}"/>">Создать аккаунт</a>
                            </li>
                        </ul>
                        <a class="btn btn-primary ms-md-2"
                           role="button" href="<c:url value="${Url.LOGIN}"/>">Войти</a>
                    </c:when>
                    <c:otherwise>
                        <c:url value="${Url.PROFILE}" var="profileUrl">
                            <c:param name="id" value="${user.id}"/>
                        </c:url>
                        <ul class="navbar-nav ms-auto">
                            <li class="nav-item">
                                <a class="nav-link" href="${profileUrl}">Профиль</a>
                            </li>
                        </ul>
                        <a class="btn btn-danger ms-md-2"
                           role="button" href="<c:url value="${Url.LOGOUT}"/>">Выйти</a>
                    </c:otherwise>
                </c:choose>
            </div>
        </div>
    </nav>
</header>
