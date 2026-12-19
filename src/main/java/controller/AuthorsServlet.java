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
    public void init() { authorDAO = new AuthorDbDAO(); }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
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
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        try {
            String action = request.getParameter("action");
            if ("delete".equals(action)) {
                authorDAO.delete(Long.parseLong(request.getParameter("id")));
            } else {
                Author author = new Author();
                author.setFullname(request.getParameter("fullname").trim());
                author.setPhone(request.getParameter("phone"));
                author.setEmail(request.getParameter("email"));
                author.setRating(Double.parseDouble(request.getParameter("rating")));
                if (author.getFullname().isEmpty()) throw new IllegalArgumentException("Введите ФИО автора");
                if ("update".equals(action)) {
                    author.setId(Long.parseLong(request.getParameter("id")));
                    authorDAO.update(author);
                } else {
                    authorDAO.insert(author);
                }
            }
            response.sendRedirect(request.getContextPath() + "/author");
        } catch (Exception e) {
            request.setAttribute("error", e.getMessage());
            doGet(request, response);
        }
    }
}
