
package lensvault;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {

    private static final String URL =
            System.getenv("LENSVAULT_DB_URL");

    private static final String USER =
            System.getenv("LENSVAULT_DB_USER");

    private static final String PASSWORD =
            System.getenv("LENSVAULT_DB_PASSWORD");

    public static Connection getConnection()
            throws SQLException {

        if (URL == null || USER == null || PASSWORD == null) {
            throw new SQLException(
                "Database configuration is missing!"
            );
        }

        try {
            Class.forName("oracle.jdbc.driver.OracleDriver");
        } catch (ClassNotFoundException e) {
            throw new SQLException(
                "Oracle JDBC Driver not found!", e
            );
        }

        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}
