import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {

    public static Connection getConnection() throws SQLException {

        String url = "jdbc:mysql://localhost:3306/retail_billing";
        String username = "root";
        String password = "123456789";

        return DriverManager.getConnection(url, username, password);
    }

    public static void main(String[] args) {

        try (Connection con = getConnection()) {

            System.out.println("Database Connected Successfully!");

        } catch (SQLException e) {

            System.out.println(e.getMessage());
        }
    }
}