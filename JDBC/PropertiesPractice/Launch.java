package JDBC.PropertiesPractice;

import java.io.FileInputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.util.Properties;

public class Launch {
    public static void main(String[] args) {
        while (true) {
            try{
                FileInputStream fis = new FileInputStream("JDBC/config.properties");
                Properties properties = new Properties();

                properties.load(fis);
                String url = (String) properties.get("mysql.url");
                String user = (String) properties.get("mysql.user");
                String pass = (String) properties.get("mysql.pass");

                Connection connection = DriverManager.getConnection(url, user, pass);
                System.out.println(connection + " -> " + connection.getCatalog());
                Thread.sleep(2000);
            }
            catch (Exception e) {
                System.out.println(e.getMessage());
            }
        }
    }
}
