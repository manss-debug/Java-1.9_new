package controller;

import dao.AuthorDbDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/deleteauthor")
public class DeleteAuthorServlet extends HttpServlet {
    private AuthorDbDAO authorDAO;

    @Override
    public void init() { authorDAO = new AuthorDbDAO(); }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try {
            Long id = Long.parseLong(request.getParameter("id"));
            authorDAO.delete(id);
            request.getSession().setAttribute("message", "Автор удалён");
        } catch (Exception e) {
            request.getSession().setAttribute("message", "Нельзя удалить автора, пока к нему привязаны книги");
        }
        response.sendRedirect(request.getContextPath() + "/author");
    }
}
