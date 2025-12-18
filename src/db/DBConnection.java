package db;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {
    // Use your actual database name
    private static final String URL = "jdbc:mariadb://localhost:3306/premier_league";
    private static final String USER = "root";       // your DB username
    private static final String PASSWORD = "";       // empty because root has no password

    public static Connection getConnection() throws SQLException {
        try {
            Class.forName("org.mariadb.jdbc.Driver"); // load MariaDB driver
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        }
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}
