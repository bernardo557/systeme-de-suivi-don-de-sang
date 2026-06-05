package data;

import java.sql.Connection;
import java.sql.DriverManager;

public class BaseDeDonnees{

    private static final String URL =
            "jdbc:mysql://localhost:3306/donsang";

    private static final String USER = "root";
    private static final String PASSWORD = "DonSang@2026";

    public static Connection getConnection() {

        try {
            return DriverManager.getConnection(URL, USER, PASSWORD);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}
