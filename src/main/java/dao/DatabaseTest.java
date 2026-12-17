
package dao;

import java.sql.Connection;

public class DatabaseTest {

    public static void main(String[] args) {

        DbConnectionBuilder builder = new DbConnectionBuilder();

        try (Connection connection = builder.getConnection()) {

            System.out.println("Подключение к PostgreSQL успешно!");
            System.out.println("База данных: "
                    + connection.getCatalog());

        } catch (Exception e) {

            System.out.println("Ошибка подключения к базе данных:");
            e.printStackTrace();
        }
    }
}
