# Лабораторная работа 1.10 — шаблоны сервлетов

Веб-приложение «Электронный каталог книг и авторов». Проект продолжает лабораторную работу 1.9 и сохраняет функциональность работы с базой данных.

## Предметная область

**Книга:** название, переплёт, издательство, год издания, жанр.

**Автор:** ФИО, телефон, E-mail, рейтинг.

## Сервлеты лабораторной 1.10

- `controller.BookTemplateServlet` — адрес `/HelloBookServlet`.
- `controller.AuthorTemplateServlet` — адрес `/HelloAuthorServlet`.
- `controller.BooksServlet` — рабочий каталог книг, адрес `/book`.
- `controller.AuthorsServlet` — рабочий каталог авторов, адрес `/author`.

Два шаблонных сервлета наследуются от `HttpServlet`, обрабатывают GET в `doGet()` и POST в `doPost()`.

## Технологии

Java 17, Maven, Jakarta Servlet API 6.0, JSP, JSTL, PostgreSQL, Apache Tomcat 10.1, Git.

## Сборка и запуск

Из корневой папки проекта выполнить:

```powershell
mvn clean package
```

Скопировать `target/persons.war` в `webapps` Tomcat 10.1 и запустить сервер.

Главная страница: `http://localhost:8080/persons/`

Проверка шаблонов:
- `http://localhost:8080/persons/HelloBookServlet`
- `http://localhost:8080/persons/HelloAuthorServlet`

Рабочие разделы:
- `http://localhost:8080/persons/book`
- `http://localhost:8080/persons/author`

Настройки подключения к БД находятся в `src/main/resources/config/config.properties`. Укажите собственные параметры PostgreSQL.
