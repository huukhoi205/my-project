package fa.training.utils;

import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

public class DBUtils {
    private static String driverClassName;
    private static String url;
    private static String username;
    private static String password;

    static {
        try (InputStream input = DBUtils.class.getClassLoader().getResourceAsStream("DBConfig.properties")) {
            Properties prop = new Properties();
            if (input == null) {
                throw new RuntimeException("Cannot find DBConfig.properties");
            }
            prop.load(input);

            driverClassName = prop.getProperty("db.driverClassName");
            url = prop.getProperty("db.url");
            username = prop.getProperty("db.username");
            password = prop.getProperty("db.password");

            Class.forName(driverClassName);
        } catch (Exception e) {
            throw new RuntimeException("Failed to load DB configuration", e);
        }
    }

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(url, username, password);
    }
}
