package JDBC;

import java.sql.Connection;
import java.sql.DriverManager;

public class Main {
    public static void main(String[] args) {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            String url = "jdbc:mysql://localhost:3306";
            String username = "root";
            String password = "";

            Connection con = DriverManager.getConnection(url, username, password);
            System.out.println(con);
        } catch (Exception e) {
            System.out.println("Class Not Found.");
        }
    }
}
