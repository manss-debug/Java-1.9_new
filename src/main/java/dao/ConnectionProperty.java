
package dao;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class ConnectionProperty {

    public static final String CONFIG_NAME = "config.properties";

    private static final Properties PROPERTY_CONFIG = new Properties();

    static {
        try (InputStream input = ConnectionProperty.class
                .getClassLoader()
                .getResourceAsStream("config/" + CONFIG_NAME)) {

            if (input == null) {
                throw new IOException("Файл config.properties не найден");
            }

            PROPERTY_CONFIG.load(input);

        } catch (IOException e) {
            throw new ExceptionInInitializerError(e);
        }
    }

    public static String getProperty(String property) {
        return PROPERTY_CONFIG.getProperty(property);
    }
}
