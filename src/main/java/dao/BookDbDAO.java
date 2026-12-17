package dao;

import domain.Author;
import domain.Book;
import exception.DAOException;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class BookDbDAO implements RepositoryDAO<Book> {
    private final ConnectionBuilder builder = new DbConnectionBuilder();
    private static final String SELECT = "SELECT b.id, b.title, b.binding, b.publisher, b.publication_year, b.genre, b.author_id, " +
            "a.fullname, a.phone, a.email, a.rating FROM books b LEFT JOIN authors a ON a.id=b.author_id ";

    @Override
    public Long insert(Book book) throws DAOException {
        String sql = "INSERT INTO books (title, binding, publisher, publication_year, genre, author_id) VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection con = builder.getConnection(); PreparedStatement pst = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            fillStatement(pst, book, false);
            pst.executeUpdate();
            try (ResultSet rs = pst.getGeneratedKeys()) { if (rs.next()) return rs.getLong(1); }
            return -1L;
        } catch (Exception e) { throw new DAOException("Не удалось добавить книгу", e); }
    }

    @Override
    public void update(Book book) throws DAOException {
        String sql = "UPDATE books SET title=?, binding=?, publisher=?, publication_year=?, genre=?, author_id=? WHERE id=?";
        try (Connection con = builder.getConnection(); PreparedStatement pst = con.prepareStatement(sql)) {
            fillStatement(pst, book, true);
            pst.executeUpdate();
        } catch (Exception e) { throw new DAOException("Не удалось изменить книгу", e); }
    }

    private void fillStatement(PreparedStatement pst, Book book, boolean update) throws Exception {
        pst.setString(1, book.getTitle());
        pst.setString(2, book.getBinding());
        pst.setString(3, book.getPublisher());
        pst.setObject(4, book.getPublicationYear());
        pst.setString(5, book.getGenre());
        pst.setObject(6, book.getAuthorId());
        if (update) pst.setLong(7, book.getId());
    }

    @Override
    public void delete(Long id) throws DAOException {
        try (Connection con = builder.getConnection(); PreparedStatement pst = con.prepareStatement("DELETE FROM books WHERE id=?")) {
            pst.setLong(1, id); pst.executeUpdate();
        } catch (Exception e) { throw new DAOException("Не удалось удалить книгу", e); }
    }

    @Override
    public Book findById(Long id) throws DAOException {
        try (Connection con = builder.getConnection(); PreparedStatement pst = con.prepareStatement(SELECT + "WHERE b.id=?")) {
            pst.setLong(1, id);
            try (ResultSet rs = pst.executeQuery()) { return rs.next() ? fill(rs) : null; }
        } catch (Exception e) { throw new DAOException("Не удалось найти книгу", e); }
    }

    @Override
    public List<Book> findAll() throws DAOException {
        List<Book> result = new ArrayList<>();
        try (Connection con = builder.getConnection(); PreparedStatement pst = con.prepareStatement(SELECT + "ORDER BY b.title"); ResultSet rs = pst.executeQuery()) {
            while (rs.next()) result.add(fill(rs));
            return result;
        } catch (Exception e) { throw new DAOException("Не удалось получить список книг", e); }
    }

    private Book fill(ResultSet rs) throws Exception {
        Author author = null;
        long authorId = rs.getLong("author_id");
        if (!rs.wasNull()) {
            Object ratingValue = rs.getObject("rating");
            author = new Author(authorId, rs.getString("fullname"), rs.getString("phone"),
                    rs.getString("email"), ratingValue == null ? null : rs.getDouble("rating"));
        }
        int year = rs.getInt("publication_year");
        Integer publicationYear = rs.wasNull() ? null : year;
        return new Book(rs.getLong("id"), rs.getString("title"), rs.getString("binding"),
                rs.getString("publisher"), publicationYear, rs.getString("genre"),
                author == null ? null : authorId, author);
    }
}
