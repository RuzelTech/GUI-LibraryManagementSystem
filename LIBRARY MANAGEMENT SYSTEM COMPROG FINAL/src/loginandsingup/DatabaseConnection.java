package loginandsingup;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConnection {
    private static final String URL = "jdbc:mysql://localhost:3306/library_database";
    private static final String USER = "root";
    private static final String PASSWORD = "";

   public static Connection getConnection() {
    try {
        Class.forName("com.mysql.cj.jdbc.Driver"); // optional for newer JDBC versions
        return DriverManager.getConnection(URL, USER, PASSWORD);
    } catch (ClassNotFoundException | SQLException e) {
        throw new RuntimeException("Database connection failed!", e);
    }
}
}




