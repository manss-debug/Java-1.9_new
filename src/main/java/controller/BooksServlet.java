package controller;

import dao.AuthorDbDAO;
import dao.BookDbDAO;
import domain.Book;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet("/book")
public class BooksServlet extends HttpServlet {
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
            String action = request.getParameter("action");
            if ("edit".equals(action)) {
                Long id = Long.parseLong(request.getParameter("id"));
                request.setAttribute("editBook", bookDAO.findById(id));
            }
            request.setAttribute("books", bookDAO.findAll());
            request.setAttribute("authors", authorDAO.findAll());
            request.getRequestDispatcher("/views/book.jsp").forward(request, response);
        } catch (Exception e) {
            throw new ServletException("Не удалось загрузить каталог книг", e);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        try {
            String action = request.getParameter("action");

            if ("delete".equals(action)) {
                Long id = Long.parseLong(request.getParameter("id"));
                bookDAO.delete(id);
            } else {
                String title = value(request, "title");
                String binding = value(request, "binding");
                String publisher = value(request, "publisher");
                String genre = value(request, "genre");
                String yearText = value(request, "publicationYear");
                String authorText = value(request, "authorId");

                if (title.isEmpty()) throw new IllegalArgumentException("Введите название книги");
                if (yearText.isEmpty()) throw new IllegalArgumentException("Введите год издания");
                if (authorText.isEmpty()) throw new IllegalArgumentException("Выберите автора");

                int year = Integer.parseInt(yearText);
                if (year < 1 || year > 2100) throw new IllegalArgumentException("Год издания должен быть от 1 до 2100");
                Long authorId = Long.parseLong(authorText);
                if (authorDAO.findById(authorId) == null) throw new IllegalArgumentException("Выбранный автор не найден");

                Book book = new Book();
                book.setTitle(title);
                book.setBinding(binding);
                book.setPublisher(publisher);
                book.setPublicationYear(year);
                book.setGenre(genre);
                book.setAuthorId(authorId);

                if ("update".equals(action)) {
                    book.setId(Long.parseLong(request.getParameter("id")));
                    bookDAO.update(book);
                    request.getSession().setAttribute("message", "Данные книги обновлены");
                } else {
                    Long id = bookDAO.insert(book);
                    request.getSession().setAttribute("message", "Книга добавлена. Код записи: " + id);
                }
            }
            if ("delete".equals(action)) request.getSession().setAttribute("message", "Книга удалена");
            response.sendRedirect(request.getContextPath() + "/book");
        } catch (NumberFormatException e) {
            request.setAttribute("error", "Проверьте числовые поля формы");
            doGet(request, response);
        } catch (Exception e) {
            request.setAttribute("error", e.getMessage() == null ? "Не удалось сохранить книгу" : e.getMessage());
            doGet(request, response);
        }
    }

    private String value(HttpServletRequest request, String name) {
        String result = request.getParameter(name);
        return result == null ? "" : result.trim();
    }
}
