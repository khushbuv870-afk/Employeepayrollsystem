import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

    public class DatabaseConnection {

        public static Connection getConnection() {
            String url   = "jdbc:mysql://localhost:3306/payrolldb?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC";


            String user = "admin123";           // Workbench username
            String password = "admin123"; // Workbench password

            try {
                Connection conn = DriverManager.getConnection(url, user, password);
                System.out.println("Connected to Database!");
                return conn;
            } catch (SQLException e) {
                e.printStackTrace();
                return null;
            }
        }
    }

