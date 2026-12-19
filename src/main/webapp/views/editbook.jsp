<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="ru">
<head>
    <meta charset="UTF-8"><meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Редактирование книги</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/bootstrap.min.css">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
<%@ include file="header.jsp" %>
<main class="container py-4">
    <div class="page-heading"><div><div class="eyebrow">КАТАЛОГ</div><h1>Редактирование книги</h1></div><a class="btn btn-outline-primary" href="${pageContext.request.contextPath}/book">Назад к книгам</a></div>
    <c:if test="${not empty error}"><div class="alert alert-danger"><c:out value="${error}"/></div></c:if>
    <div class="row g-4">
        <div class="col-lg-7">
            <div class="panel table-responsive">
                <h2>Список книг</h2>
                <table class="table align-middle mb-0"><thead><tr><th>Код</th><th>Название</th><th>Издательство</th><th>Год</th><th>Автор</th></tr></thead>
                    <tbody><c:forEach var="book" items="${books}"><tr><td>${book.id}</td><td><c:out value="${book.title}"/></td><td><c:out value="${book.publisher}"/></td><td>${book.publicationYear}</td><td><c:out value="${book.author.fullname}"/></td></tr></c:forEach></tbody>
                </table>
            </div>
        </div>
        <div class="col-lg-5"><div class="panel form-panel">
            <h2>Изменить данные книги</h2>
            <form method="post" action="${pageContext.request.contextPath}/editbook">
                <input type="hidden" name="id" value="${editBook.id}">
                <label>Код книги</label><input class="form-control" value="${editBook.id}" readonly>
                <label>Название</label><input class="form-control" name="title" required value="${editBook.title}">
                <label>Переплёт</label><select class="form-select" name="binding"><option value="Твёрдый" ${editBook.binding == 'Твёрдый' ? 'selected' : ''}>Твёрдый</option><option value="Мягкий" ${editBook.binding == 'Мягкий' ? 'selected' : ''}>Мягкий</option></select>
                <label>Издательство</label><input class="form-control" name="publisher" value="${editBook.publisher}">
                <label>Год издания</label><input class="form-control" type="number" name="publicationYear" min="1" max="2100" required value="${editBook.publicationYear}">
                <label>Жанр</label><input class="form-control" name="genre" value="${editBook.genre}">
                <label>Автор</label><select class="form-select" name="authorId" required><c:forEach var="author" items="${authors}"><option value="${author.id}" ${editBook.authorId == author.id ? 'selected' : ''}><c:out value="${author.fullname}"/></option></c:forEach></select>
                <button class="btn btn-primary w-100 mt-3" type="submit">Сохранить изменения</button>
                <a class="btn btn-light w-100 mt-2" href="${pageContext.request.contextPath}/book">Отменить</a>
            </form>
        </div></div>
    </div>
</main>
<%@ include file="footer.jsp" %>
</body></html>
