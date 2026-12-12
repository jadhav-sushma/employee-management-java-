import java.sql.Connection;
import java.sql.DriverManager;

public class DatabaseConnection {
    public static Connection getConnection() {
        try {
            String url = "jdbc:mysql://localhost:3306/employee_db";
            return DriverManager.getConnection(url, "root", "root");
        } catch (Exception e) {
            System.out.println("DB Failed: " + e.getMessage());
            return null;
        }
    }
}