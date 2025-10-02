package employeeapp;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {
    private static final String URL = "jdbc:postgresql://localhost:5432/company_db";
    private static final String USER = "postgres"; // change to your DB username
    private static final String PASSWORD = "root1234"; // change to your DB password

    public static Connection getConnection() {
        Connection con = null;
        try {
            Class.forName("org.postgresql.Driver");
            con = DriverManager.getConnection(URL, USER, PASSWORD);
            System.out.println("✅ Connected to PostgreSQL!");
        } catch (Exception e) {
            e.printStackTrace();
        }
        return con;
    }
}