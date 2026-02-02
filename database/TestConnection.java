package database;

import java.sql.Connection;

public class TestConnection {
    public static void main(String[] args) {
        try {
            Connection c = DatabaseConnection.getConnection();
            System.out.println(" Connected to database!");
            DatabaseConnection.closeQuietly(c);
        } catch (Exception e) {
            System.out.println(" Connection failed");
            e.printStackTrace();
        }
    }
}
