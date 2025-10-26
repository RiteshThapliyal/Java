package JDBC.MiniProject.crud;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class ConnectionFactory {

    private static final String DB_URL = "jdbc:mysql://localhost:3306/JDBC_Project";
    private static final String DB_USER = "root";
    private static final String DB_PASSWORD = "";

    public static Connection getConnection () {
        Connection connection = null;

        try {
            connection = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);
        } catch (Exception e) {
            System.out.println("Not Found");
        }

        return connection;
    }

//    public static void close (Connection connection) {
//        try {
//            if (connection != null) {
//                connection.close();
//            }
//        } catch (Exception e) {
//            e.printStackTrace();
//        }
//    }

//    public static void close2 (Statement st) {
//        try {
//            if (st != null) {
//                st.close();
//            }
//        } catch (Exception e) {
//            e.printStackTrace();
//        }
//    }

    // updated code after finding super set of Connection class --> autoclosable

    public static void close (AutoCloseable resourse) {
        try {
            if (resourse != null) {
                resourse.close();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
