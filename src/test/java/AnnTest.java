import org.aeonbits.owner.ConfigFactory;
import org.junit.jupiter.api.*;
import study.stepup.online.env.config.DBConfig;

import java.sql.*;

import static study.stepup.online.env.Env.DB.DB_CONFIG;

public class AnnTest {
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
    void setAnnDepartmentToHR() throws SQLException {
        // Ищем ID сотрудника с именем Ann
        String findAnn = "SELECT ID FROM Employee WHERE Name = 'Ann'";

        String annId = null;
        int count = 0;

        Statement stmt = connection.createStatement();
        ResultSet rs = stmt.executeQuery(findAnn);

        while (rs.next()) {
            count++;
            if (count == 1) {
                annId = rs.getString("ID");
            }
        }

        stmt.close();

        // Проверяем что Ann только одна
        Assertions.assertEquals(1, count, "Должен быть только один сотрудник Ann");

        // Находим ID отдела HR
        String findHR = "SELECT ID FROM Department WHERE Name = 'HR'";
        stmt = connection.createStatement();
        rs = stmt.executeQuery(findHR);

        String hrId = null;
        if (rs.next()) {
            hrId = rs.getString("ID");
        }
        stmt.close();

        // Обновляем отдел для Ann
        String update = "UPDATE Employee SET DepartmentID = ? WHERE ID = ?";
        PreparedStatement pstmt = connection.prepareStatement(update);
        pstmt.setString(1, hrId);
        pstmt.setString(2, annId);

        pstmt.executeUpdate();
        pstmt.close();
    }
}