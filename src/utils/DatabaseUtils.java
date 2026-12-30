package utils;

import java.io.IOException;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

public class DatabaseUtils {

    private static final Properties property = new Properties();

    // Load database configuration
    static {
        try (InputStream input = DatabaseUtils.class
                .getClassLoader()
                .getResourceAsStream("resources/db.properties")) {

            if (input == null) {
                throw new RuntimeException("Cannot find db.properties");
            }

            property.load(input);

            Class.forName(property.getProperty("driver"));

        } catch (IOException | ClassNotFoundException e) {
            throw new RuntimeException("Database configuration error", e);
        }
    }

    private DatabaseUtils() {
    }

    // Get database connection
    public static Connection getConnection() throws SQLException {

        String url = property.getProperty("url");
        String username = property.getProperty("user");
        String password = property.getProperty("password");

        return DriverManager.getConnection(url, username, password);
    }
}
