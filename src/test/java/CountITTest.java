import org.junit.jupiter.api.*;
import java.sql.*;

public class CountITTest {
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
    void countEmployeesInIT() throws SQLException {
        String countSQL = "SELECT COUNT(*) as count FROM Employee e " +
                "JOIN Department d ON e.DepartmentID = d.ID " +
                "WHERE d.Name = 'IT'";

        Statement stmt = connection.createStatement();
        ResultSet rs = stmt.executeQuery(countSQL);

        int count = 0;
        if (rs.next()) {
            count = rs.getInt("count");
        }

        stmt.close();

        System.out.println("Количество сотрудников в IT-отделе: " + count);
    }
}