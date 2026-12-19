<%@ page language="java" contentType="text/html; charset=UTF-8"
         pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html lang="ru">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Электронный каталог книг</title>
    <style>
        body { margin: 0; font-family: Arial, sans-serif; background: #f3f5f8; color: #333; }
        header { background: #1672e8; color: white; padding: 25px 35px; font-size: 25px; }
        .container { max-width: 650px; margin: 80px auto; padding: 35px; background: white;
            border-radius: 10px; text-align: center; box-shadow: 0 2px 10px #00000012; }
        .link { display: block; margin: 20px auto; padding: 16px; max-width: 350px;
            background: #1672e8; color: white; text-decoration: none; border-radius: 6px; }
        .link:hover { background: #0e5fc8; }
    </style>
</head>
<body>
<header>Электронный каталог книг</header>
<div class="container">
    <h2>Функции системы</h2>
    <a class="link" href="${pageContext.request.contextPath}/book">Книги</a>
    <a class="link" href="${pageContext.request.contextPath}/author">Авторы</a>
</div>
</body>
</html>
