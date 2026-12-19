package controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;

@WebServlet("/HelloAuthorServlet")
public class AuthorTemplateServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html; charset=UTF-8");
        try (PrintWriter writer = response.getWriter()) {
            writer.println("<!DOCTYPE html>");
            writer.println("<html lang=\"ru\"><head><meta charset=\"UTF-8\"><title>Сервлет авторов</title></head>");
            writer.println("<body><h2>Привет! Сервлет авторов работает.</h2>");
            writer.println("<p>Предметная область: каталог авторов книг.</p>");
            writer.println("<p><a href=\"" + request.getContextPath() + "/\">Вернуться на главную</a></p></body></html>");
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        doGet(request, response);
    }
}
