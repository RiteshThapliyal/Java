package JDBC.MiniProject.crud;

import JDBC.MiniProject.DTO.EmployeeDTO;

import java.sql.*;

public class PreparedStatementCRUD {
    public PreparedStatementCRUD () throws SQLException {
        createTable ();
    }

    Connection connection = null;
    PreparedStatement preparedStatement = null;

    public void createTable () throws SQLException {
        try {
            connection = ConnectionFactory.getConnection();
            String sql = "CREATE TABLE IF NOT EXISTS employee (sn INT AUTO_INCREMENT PRIMARY KEY,"
                    + "USERNAME varchar(30) NOT NULL UNIQUE,"
                    + "PASSWORD varchar(30),"
                    + "FULLNAME varchar(100),"
                    + "ADDRESS varchar(200),"
                    + "SALARY int );";
            preparedStatement = connection.prepareStatement(sql);

        } catch (Exception e) {
            System.out.println("Error");
        } finally {
//            try {
//                connection.close();
//            } catch (SQLException e) {
//                System.out.println("Unhandled Connection");
//            }

            // updated code
            ConnectionFactory.close(preparedStatement);
            ConnectionFactory.close(connection);
        }
    }

    public static void insert(EmployeeDTO employeeDTO) {

        Connection connection = null;
        PreparedStatement preparedStatement = null;

        try {
            String sql = "insert into employee (userName, password, fullName, address, salary) " +
                    "values(?, ?, ?, ?, ?)";

            connection = ConnectionFactory.getConnection();
            preparedStatement = connection.prepareStatement(sql);

            preparedStatement.setString(1, employeeDTO.getUserName());
            preparedStatement.setString(2, employeeDTO.getPassword());
            preparedStatement.setString(3, employeeDTO.getFullName());
            preparedStatement.setString(4, employeeDTO.getAddress());
            preparedStatement.setInt(5, employeeDTO.getSalary());

            preparedStatement.executeUpdate();

            System.out.println("Data Inserted");
        } catch (SQLException e) {
            e.printStackTrace();
        }
        finally {
            ConnectionFactory.close(preparedStatement);
            ConnectionFactory.close(connection);
        }


    }

    public static void read(String username, String password) {

        Connection connection = null;
        PreparedStatement preparedStatement = null;
        ResultSet resultSet = null;

        try {
            String sql = "select * from employee where USERNAME = ? and PASSWORD = ?";

            connection = ConnectionFactory.getConnection();
            preparedStatement = connection.prepareStatement(sql);

            preparedStatement.setString(1, username);
            preparedStatement.setString(2, password);

            resultSet = preparedStatement.executeQuery();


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
            ConnectionFactory.close(preparedStatement);
            ConnectionFactory.close(connection);
        }

    }

    public static void update(String username, int salary) {
        Connection connection = null;
        PreparedStatement preparedStatement = null;

        try {
            String sql = "update employee set salary= ? where username= ?";

            connection = ConnectionFactory.getConnection();
            preparedStatement = connection.prepareStatement(sql);

            preparedStatement.setString(1, username);
            preparedStatement.setInt(2, salary);

            int executeUpdate = preparedStatement.executeUpdate();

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
            ConnectionFactory.close(preparedStatement);
            ConnectionFactory.close(connection);
        }
    }

    public static void delete(String username) {
        Connection connection = null;
        PreparedStatement preparedStatement = null;

        try {
            String sql = "delete from employee where username= ?";

            connection = ConnectionFactory.getConnection();
            preparedStatement = connection.prepareStatement(sql);

            preparedStatement.setString(1, username);

            int executeUpdate = preparedStatement.executeUpdate();

            if (executeUpdate > 0) {
                System.out.println("Data Deleted");
            } else {
                System.out.println("User not Found");
            }


        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            ConnectionFactory.close(preparedStatement);
            ConnectionFactory.close(connection);
        }
    }
}
