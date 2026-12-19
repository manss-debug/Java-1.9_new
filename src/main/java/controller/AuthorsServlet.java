package controller;

import dao.AuthorDbDAO;
import domain.Author;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet("/author")
public class AuthorsServlet extends HttpServlet {
    private AuthorDbDAO authorDAO;

    @Override
    public void init() {
        authorDAO = new AuthorDbDAO();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        try {
            if ("edit".equals(request.getParameter("action"))) {
                request.setAttribute("editAuthor", authorDAO.findById(Long.parseLong(request.getParameter("id"))));
            }
            request.setAttribute("authors", authorDAO.findAll());
            request.getRequestDispatcher("/views/author.jsp").forward(request, response);
        } catch (Exception e) {
            throw new ServletException("Не удалось загрузить авторов", e);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        try {
            String action = request.getParameter("action");

            if ("delete".equals(action)) {
                authorDAO.delete(Long.parseLong(request.getParameter("id")));
                request.getSession().setAttribute("message", "Автор удалён");
            } else {
                String fullname = value(request, "fullname");
                String phone = value(request, "phone");
                String email = value(request, "email");
                String ratingText = value(request, "rating");

                if (fullname.isEmpty()) throw new IllegalArgumentException("Введите ФИО автора");
                if (ratingText.isEmpty()) throw new IllegalArgumentException("Введите рейтинг автора");
                double rating = Double.parseDouble(ratingText);
                if (rating < 0 || rating > 5) throw new IllegalArgumentException("Рейтинг должен быть от 0 до 5");

                Author author = new Author();
                author.setFullname(fullname);
                author.setPhone(phone);
                author.setEmail(email);
                author.setRating(rating);

                if ("update".equals(action)) {
                    author.setId(Long.parseLong(request.getParameter("id")));
                    authorDAO.update(author);
                    request.getSession().setAttribute("message", "Данные автора обновлены");
                } else {
                    Long id = authorDAO.insert(author);
                    request.getSession().setAttribute("message", "Автор добавлен. Код записи: " + id);
                }
            }
            response.sendRedirect(request.getContextPath() + "/author");
        } catch (NumberFormatException e) {
            request.setAttribute("error", "Проверьте числовые поля формы");
            doGet(request, response);
        } catch (Exception e) {
            request.setAttribute("error", e.getMessage() == null ? "Не удалось сохранить автора" : e.getMessage());
            doGet(request, response);
        }
    }

    private String value(HttpServletRequest request, String name) {
        String result = request.getParameter(name);
        return result == null ? "" : result.trim();
    }
}
