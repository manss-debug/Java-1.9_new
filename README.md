# Лабораторная работа 1.14 — Электронный каталог книг и авторов

Учебное веб-приложение на Java 17, Jakarta Servlet, JSP, JSTL, JDBC и PostgreSQL. Проект продолжает предыдущие лабораторные работы и реализует добавление новых записей в базу данных.

## Реализовано по лабораторной 1.14

- Добавление книги через форму на странице «Книги».
- Добавление автора через форму на странице «Авторы».
- Обработка отправки форм методами `doPost()` в `BooksServlet` и `AuthorsServlet`.
- Вставка записей через `BookDbDAO.insert()` и `AuthorDbDAO.insert()` с получением сгенерированного PostgreSQL идентификатора.
- После добавления выполняется перенаправление на страницу со свежим списком.
- Для книги автор выбирается из списка, загружаемого из таблицы `authors`.
- Добавлена проверка обязательных полей и числовых значений.
- Сохранены просмотр, редактирование и удаление записей из предыдущих работ.

## Структура базы данных

База данных должна содержать таблицы:

- `authors`: `id`, `fullname`, `phone`, `email`, `rating`.
- `books`: `id`, `title`, `binding`, `publisher`, `publication_year`, `genre`, `author_id`.

Поле `books.author_id` должно ссылаться на `authors.id`. Первичные ключи `id` должны генерироваться PostgreSQL автоматически.

## Настройка

Открой `src/main/resources/config/config.properties` и укажи параметры своей базы PostgreSQL:

- `db.url` — адрес базы данных;
- `db.login` — пользователь;
- `db.password` — пароль.

## Первоначальный запуск в PowerShell

Открой терминал в папке проекта, где находится `pom.xml`, затем выполни:

```powershell
mvn clean package
```

После успешной сборки появится `target/books-authors.war`. Скопируй его в `webapps` Tomcat 10.1 и запусти сервер:

```powershell
Copy-Item ".\target\books-authors.war" "C:\Program Files\Apache Software Foundation\Tomcat 10.1\webapps\"
$env:CATALINA_HOME = "C:\Program Files\Apache Software Foundation\Tomcat 10.1"
& "$env:CATALINA_HOME\bin\startup.bat"
```

Открой `http://localhost:8080/books-authors/`.

Если Tomcat уже запущен, сначала останови его через `shutdown.bat`, затем замени WAR-файл и запусти сервер снова.

## Git для лабораторной 1.14

По методичке разработка выполняется в ветке `dev6`, созданной от `master`. Перед созданием ветки убедись, что изменения предыдущих работ сохранены в `master`:

```powershell
git switch master
git pull origin master
git switch -c dev6
git add -A
git commit -m "Complete lab 1.14: create books and authors"
git push -u origin dev6
```

После проверки преподавателем ветку `dev6` следует слить с `master`.
