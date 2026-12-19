package controller;

import dao.BookDbDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/deletebook")
public class DeleteBookServlet extends HttpServlet {
    private BookDbDAO bookDAO;

    @Override
    public void init() { bookDAO = new BookDbDAO(); }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try {
            Long id = Long.parseLong(request.getParameter("id"));
            bookDAO.delete(id);
            request.getSession().setAttribute("message", "Книга удалена");
        } catch (Exception e) {
            request.getSession().setAttribute("message", "Не удалось удалить книгу");
        }
        response.sendRedirect(request.getContextPath() + "/book");
    }
}
