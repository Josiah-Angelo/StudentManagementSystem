package config;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {

    public static Connection getConnection() {

        try {

            String url = "jdbc:mysql://localhost:3306/studentmanagement_db";
            String user = "root";
            String password = "";

            Connection conn = DriverManager.getConnection(url, user, password);

            System.out.println("Database Connected Successfully");

            return conn;

        } catch (Exception e) {

            System.out.println("Database Connection Failed");
            System.out.println(e);

            return null;
        }
    }
}