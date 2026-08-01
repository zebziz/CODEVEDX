import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {

    // ---- EDIT THESE 3 LINES IF YOUR SETUP IS DIFFERENT ----
    private static final String URL = "jdbc:mysql://localhost:3306/library_db?useSSL=false&serverTimezone=UTC";
    private static final String USER = "root";
    private static final String PASSWORD = "zebi1234";
    // ---------------------------------------------------------

    public static Connection getConnection() throws SQLException {
        try {
            // Not strictly required in modern JDBC, but keeps older setups happy
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            throw new SQLException("MySQL JDBC Driver not found. Make sure the connector "
                    + "jar is on your classpath (see README.md).", e);
        }
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}
