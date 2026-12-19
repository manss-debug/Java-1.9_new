
package dao;

import java.util.List;
import exception.DAOException;

public interface RepositoryDAO<T> {

    // Добавление записи
    Long insert(T object) throws DAOException;

    // Редактирование записи
    void update(T object) throws DAOException;

    // Удаление записи
    void delete(Long id) throws DAOException;

    // Поиск записи по ID
    T findById(Long id) throws DAOException;

    // Получение всех записей
    List<T> findAll() throws DAOException;
}
