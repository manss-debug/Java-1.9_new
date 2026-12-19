<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ page import="domain.Author" %>
<%
    Author a1 = new Author(1L, "Фёдор Михайлович Достоевский", "+7 (900) 111-11-11", "dostoevsky@mail.ru", 4.9);
    Author a2 = new Author(2L, "Лев Николаевич Толстой", "+7 (900) 222-22-22", "tolstoy@mail.ru", 5.0);
    Author a3 = new Author(3L, "Александр Сергеевич Пушкин", "+7 (900) 333-33-33", "pushkin@mail.ru", 4.9);
    Author a4 = new Author(4L, "Михаил Афанасьевич Булгаков", "+7 (900) 444-44-44", "bulgakov@mail.ru", 4.8);
    Author[] authors = new Author[]{a1, a2, a3, a4};
    pageContext.setAttribute("authors", authors);
%>
<!DOCTYPE html>
<html lang="ru">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Авторы</title>
    <style>
        body { margin: 0; font-family: Arial, sans-serif; background: #f3f5f8; color: #333; }
        header { background: #1672e8; color: white; padding: 22px 35px; font-size: 24px; }
        .container { display: flex; gap: 20px; padding: 30px; }
        .panel { background: white; padding: 22px; border-radius: 8px; box-shadow: 0 2px 8px #00000012; }
        .table-panel { flex: 2; }
        .form-panel { flex: 1; }
        table { width: 100%; border-collapse: collapse; }
        th, td { padding: 12px; border-bottom: 1px solid #ddd; text-align: left; }
        th { background: #edf3fa; }
        input { width: 90%; padding: 10px; margin: 8px 0 18px; border: 1px solid #ccc; border-radius: 5px; }
        button { background: #1672e8; color: white; border: 0; padding: 11px 20px; border-radius: 5px; cursor: pointer; }
        a { color: white; margin-right: 20px; }
    </style>
</head>
<body>
<header>
    Электронный каталог книг
    <nav>
        <a href="${pageContext.request.contextPath}/book">Книги</a>
        <a href="${pageContext.request.contextPath}/author">Авторы</a>
    </nav>
</header>
<div class="container">
    <div class="panel table-panel">
        <h2>Список авторов</h2>
        <table>
            <thead>
            <tr>
                <th>Код</th>
                <th>ФИО</th>
                <th>Телефон</th>
                <th>E-mail</th>
                <th>Рейтинг</th>
                <th>Редактировать</th>
                <th>Удалить</th>
            </tr>
            </thead>
            <tbody>
            <c:forEach var="author" items="${authors}">
                <tr>
                    <td>${author.id}</td>
                    <td><c:out value="${author.fullName}"/></td>
                    <td><c:out value="${author.phone}"/></td>
                    <td><c:out value="${author.email}"/></td>
                    <td><c:out value="${author.rating}"/></td>
                    <td>✏️</td>
                    <td>🗑️</td>
                </tr>
            </c:forEach>
            </tbody>
        </table>
    </div>
    <div class="panel form-panel">
        <h2>Новый автор</h2>
        <form method="post" action="">
            <label for="fullName">ФИО</label>
            <input type="text" id="fullName" name="fullName">
            <label for="phone">Телефон</label>
            <input type="text" id="phone" name="phone">
            <label for="email">E-mail</label>
            <input type="email" id="email" name="email">
            <label for="rating">Рейтинг</label>
            <input type="number" id="rating" name="rating" min="0" max="5" step="0.1">
            <button type="submit">Добавить</button>
        </form>
    </div>
</div>
</body>
</html>
