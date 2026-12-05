
package database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {

    private static final String URL =
            System.getenv().getOrDefault(
                    "SMART_AGRI_DB_URL",
                    "jdbc:mysql://localhost:3306/smartagriculturedb"
            );

    private static final String USER =
            System.getenv().getOrDefault(
                    "SMART_AGRI_DB_USER", "root"
            );

    private static final String PASSWORD =
            System.getenv().getOrDefault(
                    "SMART_AGRI_DB_PASSWORD", "Thulasi@07"
            );

    public static Connection getConnection() throws SQLException {

        Connection con = DriverManager.getConnection(
                URL, USER, PASSWORD
        );

        System.out.println("Database Connected Successfully!");

        return con;
    }
}
