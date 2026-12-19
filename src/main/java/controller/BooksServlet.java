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
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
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
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        try {
            String action = request.getParameter("action");
            if ("delete".equals(action)) {
                bookDAO.delete(Long.parseLong(request.getParameter("id")));
            } else {
                Book book = new Book();
                book.setTitle(request.getParameter("title").trim());
                book.setBinding(request.getParameter("binding"));
                book.setPublisher(request.getParameter("publisher"));
                book.setPublicationYear(Integer.parseInt(request.getParameter("publicationYear")));
                book.setGenre(request.getParameter("genre"));
                book.setAuthorId(Long.parseLong(request.getParameter("authorId")));
                if (book.getTitle().isEmpty()) throw new IllegalArgumentException("Введите название книги");
                if ("update".equals(action)) {
                    book.setId(Long.parseLong(request.getParameter("id")));
                    bookDAO.update(book);
                } else {
                    bookDAO.insert(book);
                }
            }
            response.sendRedirect(request.getContextPath() + "/book");
        } catch (Exception e) {
            request.setAttribute("error", e.getMessage());
            doGet(request, response);
        }
    }
}
