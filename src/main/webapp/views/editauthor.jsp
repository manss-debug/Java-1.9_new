<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="ru">
<head>
    <meta charset="UTF-8"><meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Редактирование автора</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/bootstrap.min.css">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
<%@ include file="header.jsp" %>
<main class="container py-4">
    <div class="page-heading"><div><div class="eyebrow">СПРАВОЧНИК</div><h1>Редактирование автора</h1></div><a class="btn btn-outline-primary" href="${pageContext.request.contextPath}/author">Назад к авторам</a></div>
    <c:if test="${not empty error}"><div class="alert alert-danger"><c:out value="${error}"/></div></c:if>
    <div class="row g-4">
        <div class="col-lg-7"><div class="panel table-responsive">
            <h2>Список авторов</h2>
            <table class="table align-middle mb-0"><thead><tr><th>Код</th><th>ФИО</th><th>Телефон</th><th>E-mail</th><th>Рейтинг</th></tr></thead>
                <tbody><c:forEach var="author" items="${authors}"><tr><td>${author.id}</td><td><c:out value="${author.fullname}"/></td><td><c:out value="${author.phone}"/></td><td><c:out value="${author.email}"/></td><td>${author.rating}</td></tr></c:forEach></tbody>
            </table>
        </div></div>
        <div class="col-lg-5"><div class="panel form-panel">
            <h2>Изменить данные автора</h2>
            <form method="post" action="${pageContext.request.contextPath}/editauthor">
                <input type="hidden" name="id" value="${editAuthor.id}">
                <label>Код автора</label><input class="form-control" value="${editAuthor.id}" readonly>
                <label>ФИО</label><input class="form-control" name="fullname" required value="${editAuthor.fullname}">
                <label>Телефон</label><input class="form-control" name="phone" value="${editAuthor.phone}">
                <label>E-mail</label><input class="form-control" type="email" name="email" value="${editAuthor.email}">
                <label>Рейтинг</label><input class="form-control" type="number" name="rating" min="0" max="5" step="0.1" required value="${editAuthor.rating}">
                <button class="btn btn-primary w-100 mt-3" type="submit">Сохранить изменения</button>
                <a class="btn btn-light w-100 mt-2" href="${pageContext.request.contextPath}/author">Отменить</a>
            </form>
        </div></div>
    </div>
</main>
<%@ include file="footer.jsp" %>
</body></html>
