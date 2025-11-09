import org.junit.jupiter.api.Test;
import java.sql.*;

public class SimpleConnectionTest {

    @Test
    void testConnection() throws SQLException, ClassNotFoundException {
        // Явно грузим драйвер
        Class.forName("org.h2.Driver");

        // Пробуем разные URL
        String[] urls = {
                "jdbc:h2:file:C:/Users/belov/Documents/learning/inno/JAVA_AT/TestDB/app/Office/Office",
                "jdbc:h2:C:/Users/belov/Documents/learning/inno/JAVA_AT/TestDB/app/Office/Office",
                "jdbc:h2:file:./app/Office/Office"  // относительный путь
        };

        for (String url : urls) {
            try (Connection conn = DriverManager.getConnection(url, "sa", "")) {
                System.out.println("✅ Успех: " + url);
                return;
            } catch (SQLException e) {
                System.out.println("❌ Ошибка: " + url + " - " + e.getMessage());
            }
        }
    }
}