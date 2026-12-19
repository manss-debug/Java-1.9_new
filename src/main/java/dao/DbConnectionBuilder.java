
package dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DbConnectionBuilder implements ConnectionBuilder {

    public DbConnectionBuilder() {
        try {
            Class.forName(
                    ConnectionProperty.getProperty("db.driver.class")
            );
        } catch (ClassNotFoundException e) {
            throw new IllegalStateException(
                    "Не найден JDBC-драйвер PostgreSQL", e
            );
        }
    }

    @Override
    public Connection getConnection() throws SQLException {

        String url = ConnectionProperty.getProperty("db.url");
        String login = ConnectionProperty.getProperty("db.login");
        String password = ConnectionProperty.getProperty("db.password");

        return DriverManager.getConnection(url, login, password);
    }
}
