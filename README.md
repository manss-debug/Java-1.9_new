# Лабораторная работа 1.15 — Редактирование и удаление записей

Вариант: **Книги и авторы**.

## Что реализовано

- Редактирование книги на отдельной странице `editbook.jsp`.
- Сохранение изменений книги через `EditBookServlet` и `BookDbDAO.update()`.
- Удаление книги через `DeleteBookServlet` и `BookDbDAO.delete()` с подтверждением действия в браузере.
- Редактирование автора на отдельной странице `editauthor.jsp`.
- Сохранение изменений автора через `EditAuthorServlet` и `AuthorDbDAO.update()`.
- Удаление автора через `DeleteAuthorServlet` и `AuthorDbDAO.delete()` с подтверждением действия.
- Код записи отображается в форме и недоступен для изменения.
- После выполнения операции пользователь возвращается к соответствующему списку.
- Удаление автора, к которому привязаны книги, не выполняется; выводится сообщение.

## Структура базы данных

Проект использует PostgreSQL и таблицы `books` и `authors`, созданные для предыдущих лабораторных работ. Структура таблиц и файл подключения `src/main/resources/config/config.properties` сохраняются без изменений.

## Запуск

1. Открыть проект в IntelliJ IDEA как Maven-проект.
2. Проверить параметры подключения к PostgreSQL в `src/main/resources/config/config.properties`.
3. Выполнить в терминале из папки с `pom.xml`:

```powershell
mvn clean package
```

4. Скопировать WAR в Tomcat 10.1:

```powershell
Copy-Item ".\target\books-authors.war" "C:\Program Files\Apache Software Foundation\Tomcat 10.1\webapps\"
```

5. Запустить Tomcat:

```powershell
$env:CATALINA_HOME = "C:\Program Files\Apache Software Foundation\Tomcat 10.1"
& "$env:CATALINA_HOME\bin\startup.bat"
```

6. Открыть в браузере `http://localhost:8080/books-authors/`.

## Git

По методическим указаниям лабораторной работы разработка выполняется в ветке `dev7`, созданной на основе `master`. После проверки преподавателем ветку `dev7` необходимо слить с `master`.
