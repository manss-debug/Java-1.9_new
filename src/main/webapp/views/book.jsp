<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ page import="domain.Author" %>
<%@ page import="domain.Book" %>
<%
    Author a1 = new Author(1L, "Фёдор Михайлович Достоевский", "+7 (900) 111-11-11", "dostoevsky@mail.ru", 4.9);
    Author a2 = new Author(2L, "Лев Николаевич Толстой", "+7 (900) 222-22-22", "tolstoy@mail.ru", 5.0);
    Author a3 = new Author(3L, "Александр Сергеевич Пушкин", "+7 (900) 333-33-33", "pushkin@mail.ru", 4.9);
    Author a4 = new Author(4L, "Михаил Афанасьевич Булгаков", "+7 (900) 444-44-44", "bulgakov@mail.ru", 4.8);

    Author[] authors = new Author[]{a1, a2, a3, a4};
    pageContext.setAttribute("authors", authors);

    Book b1 = new Book(1L, "Преступление и наказание", "Твёрдый", "Эксмо", 2020, "Роман", 1L, a1);
    Book b2 = new Book(2L, "Война и мир", "Твёрдый", "Азбука", 2021, "Роман", 2L, a2);
    Book b3 = new Book(3L, "Евгений Онегин", "Твёрдый", "Азбука", 2018, "Роман в стихах", 3L, a3);
    Book b4 = new Book(4L, "Мастер и Маргарита", "Твёрдый", "АСТ", 2022, "Роман", 4L, a4);

    Book[] books = new Book[]{b1, b2, b3, b4};
    pageContext.setAttribute("books", books);
%>
<!DOCTYPE html>
<html lang="ru">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Книги</title>
    <style>
        body { margin: 0; font-family: Arial, sans-serif; background: #f3f5f8; color: #333; }
        header { background: #1672e8; color: white; padding: 22px 35px; font-size: 24px; }
        .container { display: flex; gap: 20px; padding: 30px; }
        .panel { background: white; padding: 22px; border-radius: 8px; box-shadow: 0 2px 8px #00000012; }
        .table-panel { flex: 3; }
        .form-panel { flex: 1; min-width: 230px; }
        table { width: 100%; border-collapse: collapse; font-size: 14px; }
        th, td { padding: 10px; border-bottom: 1px solid #ddd; text-align: left; }
        th { background: #edf3fa; }
        input, select { width: 95%; box-sizing: border-box; padding: 9px; margin: 7px 0 14px;
            border: 1px solid #ccc; border-radius: 5px; }
        button { background: #1672e8; color: white; border: 0; padding: 11px 20px;
            border-radius: 5px; cursor: pointer; }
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
        <h2>Список книг</h2>
        <table>
            <thead>
            <tr>
                <th>Код</th>
                <th>Название</th>
                <th>Переплёт</th>
                <th>Издательство</th>
                <th>Год издания</th>
                <th>Жанр</th>
                <th>Автор</th>
                <th>Редактировать</th>
                <th>Удалить</th>
            </tr>
            </thead>
            <tbody>
            <c:forEach var="book" items="${books}">
                <tr>
                    <td>${book.id}</td>
                    <td><c:out value="${book.title}"/></td>
                    <td><c:out value="${book.binding}"/></td>
                    <td><c:out value="${book.publisher}"/></td>
                    <td><c:out value="${book.publicationYear}"/></td>
                    <td><c:out value="${book.genre}"/></td>
                    <td><c:out value="${book.author}"/></td>
                    <td>✏️</td>
                    <td>🗑️</td>
                </tr>
            </c:forEach>
            </tbody>
        </table>
    </div>
    <div class="panel form-panel">
        <h2>Новая книга</h2>
        <form method="post" action="">
            <label for="title">Название</label>
            <input type="text" id="title" name="title">
            <label for="binding">Переплёт</label>
            <input type="text" id="binding" name="binding">
            <label for="publisher">Издательство</label>
            <input type="text" id="publisher" name="publisher">
            <label for="publicationYear">Год издания</label>
            <input type="number" id="publicationYear" name="publicationYear">
            <label for="genre">Жанр</label>
            <input type="text" id="genre" name="genre">
            <label for="author">Автор</label>
            <select id="author" name="author">
                <option value="">Выберите автора</option>
                <c:forEach var="author" items="${authors}">
                    <option value="${author.id}"><c:out value="${author.fullName}"/></option>
                </c:forEach>
            </select>
            <button type="submit">Добавить</button>
        </form>
    </div>
</div>
</body>
</html>
