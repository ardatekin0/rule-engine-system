package infrastructure;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConnection {

    private static DatabaseConnection instance; // Singleton instance
    private Connection connection;

    private static final String USERNAME = "your_username";
    private static final String PASSWORD = "your_password";
    private static final String DB_URL = "jdbc:mysql://localhost:3306/rule_engine_system";

    private DatabaseConnection() throws SQLException {
        try {
            this.connection = DriverManager.getConnection(DB_URL, USERNAME, PASSWORD);
            System.out.println("Connecting to database...");
        } catch (SQLException e) {
            System.err.println("Database connection failed: " + e.getMessage());
            throw e;
        }
    }

    public static DatabaseConnection getInstance() throws SQLException {
        if (instance == null) {
            instance = new DatabaseConnection();
        } else if (instance.getConnection().isClosed()) {
            instance = new DatabaseConnection();
        }
        return instance;
    }

    public Connection getConnection() {
        return connection;
    }

    public void showErrorMessage(SQLException exception){
        System.out.println(exception.getMessage());
    }
}
