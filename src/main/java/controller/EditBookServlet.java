package controller;

import dao.AuthorDbDAO;
import dao.BookDbDAO;
import domain.Book;
import exception.DAOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/editbook")
public class EditBookServlet extends HttpServlet {
    private BookDbDAO bookDAO;
    private AuthorDbDAO authorDAO;

    @Override
    public void init() {
        bookDAO = new BookDbDAO();
        authorDAO = new AuthorDbDAO();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        try {
            Long id = Long.parseLong(request.getParameter("id"));
            Book book = bookDAO.findById(id);
            if (book == null) {
                response.sendRedirect(request.getContextPath() + "/book");
                return;
            }
            request.setAttribute("editBook", book);
            request.setAttribute("books", bookDAO.findAll());
            request.setAttribute("authors", authorDAO.findAll());
            request.getRequestDispatcher("/views/editbook.jsp").forward(request, response);
        } catch (Exception e) {
            throw new ServletException("Не удалось открыть книгу для редактирования", e);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        try {
            Long id = Long.parseLong(request.getParameter("id"));
            String title = value(request, "title");
            String binding = value(request, "binding");
            String publisher = value(request, "publisher");
            String genre = value(request, "genre");
            int year = Integer.parseInt(value(request, "publicationYear"));
            Long authorId = Long.parseLong(value(request, "authorId"));
            if (title.isEmpty()) throw new IllegalArgumentException("Введите название книги");
            if (year < 1 || year > 2100) throw new IllegalArgumentException("Год должен быть от 1 до 2100");
            if (authorDAO.findById(authorId) == null) throw new IllegalArgumentException("Автор не найден");

            Book book = new Book();
            book.setId(id);
            book.setTitle(title);
            book.setBinding(binding);
            book.setPublisher(publisher);
            book.setPublicationYear(year);
            book.setGenre(genre);
            book.setAuthorId(authorId);
            bookDAO.update(book);
            request.getSession().setAttribute("message", "Данные книги обновлены");
            response.sendRedirect(request.getContextPath() + "/book");
        } catch (Exception e) {
            request.getSession().setAttribute("message", e.getMessage() == null ? "Не удалось изменить книгу" : e.getMessage());
            response.sendRedirect(request.getContextPath() + "/book");
        }
    }

    private String value(HttpServletRequest request, String name) {
        String value = request.getParameter(name);
        return value == null ? "" : value.trim();
    }
}
