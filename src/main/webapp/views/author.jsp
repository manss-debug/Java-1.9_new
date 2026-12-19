<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="ru">
<head>
    <meta charset="UTF-8"><meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Авторы</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/bootstrap.min.css">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
<%@ include file="header.jsp" %>
<main class="container py-4">
    <div class="page-heading"><div><div class="eyebrow">СПРАВОЧНИК</div><h1>Список авторов</h1></div><a class="btn btn-outline-primary" href="${pageContext.request.contextPath}/">На главную</a></div>
    <c:if test="${not empty error}"><div class="alert alert-danger"><c:out value="${error}"/></div></c:if>
    <c:if test="${not empty sessionScope.message}"><div class="alert alert-success"><c:out value="${sessionScope.message}"/></div><c:remove var="message" scope="session"/></c:if>
    <div class="row g-4">
        <div class="col-lg-8">
            <div class="panel table-responsive"><table class="table align-middle mb-0">
                <thead><tr><th>ФИО</th><th>Телефон</th><th>E-mail</th><th>Рейтинг</th><th>Действия</th></tr></thead>
                <tbody><c:forEach var="author" items="${authors}"><tr>
                    <td><strong><c:out value="${author.fullname}"/></strong></td><td><c:out value="${author.phone}"/></td><td><c:out value="${author.email}"/></td><td><c:out value="${author.rating}"/></td>
                    <td class="actions"><a class="btn btn-sm btn-outline-primary" href="${pageContext.request.contextPath}/author?action=edit&id=${author.id}">✏️</a>
                        <form method="post" action="${pageContext.request.contextPath}/author" onsubmit="return confirm('Удалить автора?')"><input type="hidden" name="action" value="delete"><input type="hidden" name="id" value="${author.id}"><button class="btn btn-sm btn-outline-danger" type="submit">🗑️</button></form></td>
                </tr></c:forEach><c:if test="${empty authors}"><tr><td colspan="5" class="text-center text-secondary py-4">Авторов пока нет</td></tr></c:if></tbody>
            </table></div>
        </div>
        <div class="col-lg-4"><div class="panel form-panel">
            <h2><c:choose><c:when test="${not empty editAuthor}">Изменить автора</c:when><c:otherwise>Новый автор</c:otherwise></c:choose></h2>
            <form method="post" action="${pageContext.request.contextPath}/author">
                <input type="hidden" name="action" value="${not empty editAuthor ? 'update' : 'create'}"><c:if test="${not empty editAuthor}"><input type="hidden" name="id" value="${editAuthor.id}"></c:if>
                <label>ФИО</label><input class="form-control" name="fullname" required value="${editAuthor.fullname}" placeholder="Фамилия Имя Отчество">
                <label>Телефон</label><input class="form-control" name="phone" value="${editAuthor.phone}" placeholder="+7 900 000-00-00">
                <label>E-mail</label><input class="form-control" type="email" name="email" value="${editAuthor.email}" placeholder="author@mail.ru">
                <label>Рейтинг</label><input class="form-control" type="number" name="rating" min="0" max="5" step="0.1" required value="${not empty editAuthor ? editAuthor.rating : '5.0'}">
                <button class="btn btn-primary w-100 mt-3" type="submit"><c:choose><c:when test="${not empty editAuthor}">Сохранить</c:when><c:otherwise>Добавить автора</c:otherwise></c:choose></button>
                <c:if test="${not empty editAuthor}"><a class="btn btn-light w-100 mt-2" href="${pageContext.request.contextPath}/author">Отмена</a></c:if>
            </form>
        </div></div>
    </div>
</main>
<%@ include file="footer.jsp" %>
</body></html>
