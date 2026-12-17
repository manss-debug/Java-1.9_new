package dao;

import domain.Author;
import exception.DAOException;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class AuthorDbDAO implements RepositoryDAO<Author> {
    private final ConnectionBuilder builder = new DbConnectionBuilder();

    @Override
    public Long insert(Author author) throws DAOException {
        String sql = "INSERT INTO authors (fullname, phone, email, rating) VALUES (?, ?, ?, ?)";
        try (Connection con = builder.getConnection();
             PreparedStatement pst = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            pst.setString(1, author.getFullname());
            pst.setString(2, author.getPhone());
            pst.setString(3, author.getEmail());
            pst.setObject(4, author.getRating());
            pst.executeUpdate();
            try (ResultSet rs = pst.getGeneratedKeys()) {
                if (rs.next()) return rs.getLong(1);
            }
            return -1L;
        } catch (Exception e) {
            throw new DAOException("Не удалось добавить автора", e);
        }
    }

    @Override
    public void update(Author author) throws DAOException {
        String sql = "UPDATE authors SET fullname=?, phone=?, email=?, rating=? WHERE id=?";
        try (Connection con = builder.getConnection(); PreparedStatement pst = con.prepareStatement(sql)) {
            pst.setString(1, author.getFullname());
            pst.setString(2, author.getPhone());
            pst.setString(3, author.getEmail());
            pst.setObject(4, author.getRating());
            pst.setLong(5, author.getId());
            pst.executeUpdate();
        } catch (Exception e) {
            throw new DAOException("Не удалось изменить автора", e);
        }
    }

    @Override
    public void delete(Long id) throws DAOException {
        try (Connection con = builder.getConnection(); PreparedStatement pst = con.prepareStatement("DELETE FROM authors WHERE id=?")) {
            pst.setLong(1, id);
            pst.executeUpdate();
        } catch (Exception e) {
            throw new DAOException("Нельзя удалить автора, пока к нему привязаны книги", e);
        }
    }

    @Override
    public Author findById(Long id) throws DAOException {
        try (Connection con = builder.getConnection(); PreparedStatement pst = con.prepareStatement("SELECT * FROM authors WHERE id=?")) {
            pst.setLong(1, id);
            try (ResultSet rs = pst.executeQuery()) {
                return rs.next() ? fill(rs) : null;
            }
        } catch (Exception e) {
            throw new DAOException("Не удалось найти автора", e);
        }
    }

    @Override
    public List<Author> findAll() throws DAOException {
        List<Author> result = new ArrayList<>();
        try (Connection con = builder.getConnection();
             PreparedStatement pst = con.prepareStatement("SELECT * FROM authors ORDER BY fullname");
             ResultSet rs = pst.executeQuery()) {
            while (rs.next()) result.add(fill(rs));
            return result;
        } catch (Exception e) {
            throw new DAOException("Не удалось получить список авторов", e);
        }
    }

    private Author fill(ResultSet rs) throws Exception {
        return new Author(rs.getLong("id"), rs.getString("fullname"), rs.getString("phone"),
                rs.getString("email"), rs.getObject("rating") == null ? null : rs.getDouble("rating"));
    }
}
