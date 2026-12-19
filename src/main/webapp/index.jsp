<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html lang="ru">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Электронный каталог</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/bootstrap.min.css">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
<%@ include file="/views/header.jsp" %>
<main class="container py-5">
    <div class="intro mb-4">
        <div class="eyebrow">ЭЛЕКТРОННАЯ БИБЛИОТЕКА</div>
        <h1>Каталог книг и авторов</h1>
        <p class="text-secondary">Система для хранения и управления информацией о книгах и авторах.</p>
    </div>
    <div class="row g-4">
        <div class="col-md-6"><a class="function-card" href="${pageContext.request.contextPath}/book"><div class="function-icon">📚</div><div><h2>Книги</h2><p>Просмотр, добавление, изменение и удаление книг.</p></div><span class="card-arrow">→</span></a></div>
        <div class="col-md-6"><a class="function-card" href="${pageContext.request.contextPath}/author"><div class="function-icon">✍️</div><div><h2>Авторы</h2><p>Информация об авторах, контактах и рейтинге.</p></div><span class="card-arrow">→</span></a></div>
    </div>
    <div class="mt-5">
        <h2 class="h5 mb-3">Проверка шаблонов сервлетов (лабораторная 1.10)</h2>
        <p><a href="${pageContext.request.contextPath}/HelloBookServlet">Проверить сервлет книг</a></p>
        <p><a href="${pageContext.request.contextPath}/HelloAuthorServlet">Проверить сервлет авторов</a></p>
    </div>
</main>
<%@ include file="/views/footer.jsp" %>
</body>
</html>
