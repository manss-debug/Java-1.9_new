# Лабораторный проект — Электронный каталог книг и авторов

Учебное веб-приложение на Java EE (Jakarta), JSP, Servlets, JDBC и PostgreSQL.

## Возможности
- Просмотр, добавление, редактирование и удаление книг.
- Просмотр, добавление, редактирование и удаление авторов.
- Связь книги с автором.
- Хранение данных в PostgreSQL через DAO.

## Структура базы данных
Приложение использует таблицы `authors` и `books`.

`authors`: `id`, `fullname`, `phone`, `email`, `rating`.

`books`: `id`, `title`, `binding`, `publisher`, `publication_year`, `genre`, `author_id`.

## Настройка подключения
Измени параметры в `src/main/resources/config/config.properties` под свою базу PostgreSQL:

- `db.url` — JDBC URL;
- `db.login` — пользователь;
- `db.password` — пароль.

## Запуск
1. Установи JDK 17 или новее и Apache Tomcat 10.1.
2. Убедись, что в PostgreSQL созданы таблицы `authors` и `books`.
3. Выполни `mvn clean package`.
4. Скопируй `target/persons.war` в папку `webapps` Tomcat 10.1.
5. Запусти Tomcat и открой `http://localhost:8080/persons/`.

Если к автору привязаны книги, сначала переназначь или удали эти книги, затем удаляй автора.
