package JDBC.MiniProject.crud;

import JDBC.MiniProject.DTO.EmployeeDTO;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class Crud {

    public Crud () throws SQLException {
        createTable ();
    }

    Connection connection = null;
    Statement statement = null;

    public void createTable () throws SQLException {
        try {
            connection = ConnectionFactory.getConnection();
            String sql = "CREATE TABLE IF NOT EXISTS employee (sn INT AUTO_INCREMENT PRIMARY KEY,"
                    + "USERNAME varchar(30) NOT NULL UNIQUE,"
                    + "PASSWORD varchar(30),"
                    + "FULLNAME varchar(100),"
                    + "ADDRESS varchar(200),"
                    + "SALARY int );";
            statement = connection.createStatement();
            statement.executeUpdate(sql);
        } catch (Exception e) {
            System.out.println("Error");
        } finally {
//            try {
//                connection.close();
//            } catch (SQLException e) {
//                System.out.println("Unhandled Connection");
//            }

            // updated code
            ConnectionFactory.close(statement);
            ConnectionFactory.close(connection);
        }
    }

    public static void insert(EmployeeDTO employeeDTO) {

        Connection connection = null;
        Statement statement = null;

        try {
            String sql = "insert into employee (userName, password, fullName, address, salary) " +
                    "values('"+employeeDTO.getUserName()+"','"+employeeDTO.getPassword()+"', '"+employeeDTO.getFullName()+"', '"+employeeDTO.getAddress()+"', "+employeeDTO.getSalary()+")";

            connection = ConnectionFactory.getConnection();
            statement = connection.createStatement();
            statement.executeUpdate(sql);
            System.out.println("Data Inserted");
//            System.out.println(executeUpdate);  --> to check only for the output of sql query
        } catch (SQLException e) {
            e.printStackTrace();
        }
        finally {
            ConnectionFactory.close(statement);
            ConnectionFactory.close(connection);
        }


    }

    public static void read(String username, String password) {

        Connection connection = null;
        Statement statement = null;
        ResultSet resultSet = null;

        try {
            String sql = "select * from employee where USERNAME = '"+username+"' and PASSWORD = '"+password+"'";

            connection = ConnectionFactory.getConnection();
            statement = connection.createStatement();
            resultSet = statement.executeQuery(sql);

            // MANUAL WORK REPLACED BY WHILE LOOP or IF as per use

//            boolean next = resultSet.next();
//
//            int sn = resultSet.getInt("sn");
//            String userName = resultSet.getString("username");
//            String password = resultSet.getString("password");
//            String fullName = resultSet.getString("fullName");
//            String address = resultSet.getString("address");
//            int salary = resultSet.getInt("salary");

            if (resultSet.next()) {
                int getSn = resultSet.getInt("sn");
                String getUserName = resultSet.getString("username");
                String getPassword = resultSet.getString("password");
                String getFullName = resultSet.getString("fullName");
                String getAddress = resultSet.getString("address");
                int getSalary = resultSet.getInt("salary");

                System.out.println("SN: " + getSn);
                System.out.println("Username: " + getUserName);
                System.out.println("Password: " + getPassword);
                System.out.println("Full Name: " + getFullName);
                System.out.println("Address: " + getAddress);
                System.out.println("Salary: " + getSalary);
            }
            else {
                System.out.println("User Not Found");
            }

//            System.out.println(executeUpdate);  --> to check only for the output of sql query
        } catch (SQLException e) {
            e.printStackTrace();
        }
        finally {
            ConnectionFactory.close(resultSet);
            ConnectionFactory.close(statement);
            ConnectionFactory.close(connection);
        }

    }

    public static void update(String username, int salary) {
        Connection connection = null;
        Statement statement = null;

        try {
            String sql = "update employee set salary="+salary+" where username='"+username+"'";

            connection = ConnectionFactory.getConnection();
            statement = connection.createStatement();
            int executeUpdate = statement.executeUpdate(sql);

            if (executeUpdate > 0) {
                System.out.println("Data Updated");
            }
            else {
                System.out.println("User not Found");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        finally {
            ConnectionFactory.close(statement);
            ConnectionFactory.close(connection);
        }
    }

    public static void delete(String username) {
        Connection connection = null;
        Statement statement = null;

        try {
            String sql = "delete from employee where username='"+username+"'";

            connection = ConnectionFactory.getConnection();
            statement = connection.createStatement();
            int executeUpdate = statement.executeUpdate(sql);

            if (executeUpdate > 0) {
                System.out.println("Data Deleted");
            }
            else {
                System.out.println("User not Found");
            }


        } catch (SQLException e) {
            e.printStackTrace();
        }
        finally {
            ConnectionFactory.close(statement);
            ConnectionFactory.close(connection);
        }
    }
}
