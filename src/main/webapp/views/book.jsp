<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="ru">
<head>
    <meta charset="UTF-8"><meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Книги</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/bootstrap.min.css">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
<%@ include file="header.jsp" %>
<main class="container py-4">
    <div class="page-heading"><div><div class="eyebrow">КАТАЛОГ</div><h1>Список книг</h1></div><a class="btn btn-outline-primary" href="${pageContext.request.contextPath}/">На главную</a></div>
    <c:if test="${not empty error}"><div class="alert alert-danger"><c:out value="${error}"/></div></c:if>
    <c:if test="${not empty sessionScope.message}"><div class="alert alert-success"><c:out value="${sessionScope.message}"/></div><c:remove var="message" scope="session"/></c:if>
    <div class="row g-4">
        <div class="col-lg-8">
            <div class="panel table-responsive">
                <table class="table align-middle mb-0">
                    <thead><tr><th>Название</th><th>Переплёт</th><th>Издательство</th><th>Год</th><th>Жанр</th><th>Автор</th><th>Действия</th></tr></thead>
                    <tbody>
                    <c:forEach var="book" items="${books}">
                        <tr>
                            <td><strong><c:out value="${book.title}"/></strong></td><td><c:out value="${book.binding}"/></td>
                            <td><c:out value="${book.publisher}"/></td><td><c:out value="${book.publicationYear}"/></td>
                            <td><c:out value="${book.genre}"/></td><td><c:out value="${book.author.fullname}"/></td>
                            <td class="actions">
                                <a class="btn btn-sm btn-outline-primary" href="${pageContext.request.contextPath}/book?action=edit&id=${book.id}">✏️</a>
                                <form method="post" action="${pageContext.request.contextPath}/book" onsubmit="return confirm('Удалить книгу?')">
                                    <input type="hidden" name="action" value="delete"><input type="hidden" name="id" value="${book.id}">
                                    <button class="btn btn-sm btn-outline-danger" type="submit">🗑️</button>
                                </form>
                            </td>
                        </tr>
                    </c:forEach>
                    <c:if test="${empty books}"><tr><td colspan="7" class="text-center text-secondary py-4">Книг пока нет</td></tr></c:if>
                    </tbody>
                </table>
            </div>
        </div>
        <div class="col-lg-4">
            <div class="panel form-panel">
                <h2><c:choose><c:when test="${not empty editBook}">Изменить книгу</c:when><c:otherwise>Новая книга</c:otherwise></c:choose></h2>
                <form method="post" action="${pageContext.request.contextPath}/book">
                    <input type="hidden" name="action" value="${not empty editBook ? 'update' : 'create'}">
                    <c:if test="${not empty editBook}"><input type="hidden" name="id" value="${editBook.id}"></c:if>
                    <label>Название</label><input class="form-control" name="title" required value="${editBook.title}" placeholder="Название книги">
                    <label>Переплёт</label><select class="form-select" name="binding"><option value="Твёрдый" ${editBook.binding == 'Твёрдый' ? 'selected' : ''}>Твёрдый</option><option value="Мягкий" ${editBook.binding == 'Мягкий' ? 'selected' : ''}>Мягкий</option></select>
                    <label>Издательство</label><input class="form-control" name="publisher" value="${editBook.publisher}" placeholder="Издательство">
                    <label>Год издания</label><input class="form-control" type="number" name="publicationYear" min="1" max="2100" required value="${not empty editBook ? editBook.publicationYear : 2026}">
                    <label>Жанр</label><input class="form-control" name="genre" value="${editBook.genre}" placeholder="Жанр">
                    <label>Автор</label><select class="form-select" name="authorId" required><option value="">Выберите автора</option><c:forEach var="author" items="${authors}"><option value="${author.id}" ${editBook.authorId == author.id ? 'selected' : ''}><c:out value="${author.fullname}"/></option></c:forEach></select>
                    <button class="btn btn-primary w-100 mt-3" type="submit"><c:choose><c:when test="${not empty editBook}">Сохранить</c:when><c:otherwise>Добавить книгу</c:otherwise></c:choose></button>
                    <c:if test="${not empty editBook}"><a class="btn btn-light w-100 mt-2" href="${pageContext.request.contextPath}/book">Отмена</a></c:if>
                </form>
            </div>
        </div>
    </div>
</main>
<%@ include file="footer.jsp" %>
</body></html>
