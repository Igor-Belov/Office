import study.stepup.online.env.Env;

import java.sql.*;


public class DatabaseConnection {
//    private static final String DB_URL = Env.DB.DB_CONFIG.h2JdbcUrl();
    private static final String DB_URL = "jdbc:h2:C:/Users/belov/Documents/learning/inno/JAVA_AT/TestDB/app/Office/Office";
    private static final String USER = Env.DB.DB_CONFIG.user();
    private static final String PASSWORD = Env.DB.DB_CONFIG.password();
    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(DB_URL);
    }
}