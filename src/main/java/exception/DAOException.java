
package exception;

public class DAOException extends RuntimeException {

    // Конструктор с сообщением об ошибке
    public DAOException(String message) {
        super(message);
    }

    // Конструктор с причиной ошибки
    public DAOException(Throwable cause) {
        super(cause);
    }

    // Конструктор с сообщением и причиной ошибки
    public DAOException(String message, Throwable cause) {
        super(message, cause);
    }
}
