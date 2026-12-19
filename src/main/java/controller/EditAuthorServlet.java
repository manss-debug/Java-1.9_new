package controller;

import dao.AuthorDbDAO;
import domain.Author;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/editauthor")
public class EditAuthorServlet extends HttpServlet {
    private AuthorDbDAO authorDAO;

    @Override
    public void init() { authorDAO = new AuthorDbDAO(); }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        try {
            Long id = Long.parseLong(request.getParameter("id"));
            Author author = authorDAO.findById(id);
            if (author == null) {
                response.sendRedirect(request.getContextPath() + "/author");
                return;
            }
            request.setAttribute("editAuthor", author);
            request.setAttribute("authors", authorDAO.findAll());
            request.getRequestDispatcher("/views/editauthor.jsp").forward(request, response);
        } catch (Exception e) {
            throw new ServletException("Не удалось открыть автора для редактирования", e);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        try {
            Long id = Long.parseLong(request.getParameter("id"));
            String fullname = value(request, "fullname");
            String phone = value(request, "phone");
            String email = value(request, "email");
            String ratingText = value(request, "rating");
            if (fullname.isEmpty()) throw new IllegalArgumentException("Введите ФИО автора");
            double rating = Double.parseDouble(ratingText);
            if (rating < 0 || rating > 5) throw new IllegalArgumentException("Рейтинг должен быть от 0 до 5");

            Author author = new Author();
            author.setId(id);
            author.setFullname(fullname);
            author.setPhone(phone);
            author.setEmail(email);
            author.setRating(rating);
            authorDAO.update(author);
            request.getSession().setAttribute("message", "Данные автора обновлены");
            response.sendRedirect(request.getContextPath() + "/author");
        } catch (Exception e) {
            request.getSession().setAttribute("message", e.getMessage() == null ? "Не удалось изменить автора" : e.getMessage());
            response.sendRedirect(request.getContextPath() + "/author");
        }
    }

    private String value(HttpServletRequest request, String name) {
        String value = request.getParameter(name);
        return value == null ? "" : value.trim();
    }
}
