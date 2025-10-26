package JDBC.HikariCP;

import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;

import java.io.FileInputStream;
import java.sql.Connection;
import java.util.Properties;

public class Launch {
    public static void main(String[] args) {
        HikariDataSource hikariDataSource = null;

        try {
            FileInputStream fis = new FileInputStream("JDBC/config.properties");
            Properties properties = new Properties();
            properties.load(fis);

            HikariConfig hikariConfig = new HikariConfig();
            hikariConfig.setJdbcUrl((String) properties.get("mysql.url"));
            hikariConfig.setUsername((String) properties.get("mysql.user"));
            hikariConfig.setPassword((String) properties.get("mysql.pass"));

            // we can also set the size of the pool
            hikariConfig.setMinimumIdle(20);
            hikariConfig.setMaximumPoolSize(100);

            hikariDataSource = new HikariDataSource(hikariConfig);

            Connection connection = hikariDataSource.getConnection();
            System.out.println(connection);

            connection.close();
        }
        catch (Exception e) {
            throw new RuntimeException(e);
        }
        finally {
            hikariDataSource.close();
        }
    }
}
