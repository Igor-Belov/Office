import org.junit.jupiter.api.*;
import java.sql.*;

public class NameTest {
    private Connection connection;

    @BeforeEach
    void setup() throws SQLException {
        connection = DatabaseConnection.getConnection();
    }

    @AfterEach
    void cleanup() throws SQLException {
        if (connection != null) {
            connection.close();
        }
    }

    @Test
    void fixEmployeeNamesCase() throws SQLException {
        // Получаем всех сотрудников с именами в маленьком регистре
        String findNames = "SELECT ID, Name FROM Employee WHERE Name != UPPER(Name)";

        Statement stmt = connection.createStatement();
        ResultSet rs = stmt.executeQuery(findNames);

        int fixedCount = 0;

        // Проходим по всем сотрудникам с именами в маленьком регистре
        while (rs.next()) {
            String id = rs.getString("ID");
            String name = rs.getString("Name");

            // Исправляем имя на большую букву
            String fixedName = name.substring(0, 1).toUpperCase() + name.substring(1).toLowerCase();

            // Обновляем имя в базе
            String update = "UPDATE Employee SET Name = ? WHERE ID = ?";
            PreparedStatement pstmt = connection.prepareStatement(update);
            pstmt.setString(1, fixedName);
            pstmt.setString(2, id);

            pstmt.executeUpdate();
            pstmt.close();

            fixedCount++;
        }

        stmt.close();

        // Выводим количество исправленных имен
        System.out.println("Исправлено имен: " + fixedCount);
    }
}