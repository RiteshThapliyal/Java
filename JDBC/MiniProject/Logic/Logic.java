package JDBC.MiniProject.Logic;

import JDBC.MiniProject.DTO.EmployeeDTO;
import JDBC.MiniProject.crud.Crud;
import JDBC.MiniProject.crud.PreparedStatementCRUD;

import java.sql.SQLException;
import java.util.Scanner;

public class Logic {

    private final int Insert_Data = 1;
    private final int Read_Data = 2;
    private final int Update_Data = 3;
    private final int Delete_Data = 4;
    private final int Exit = 5;
    private static final int MAX_LIMIT = 3;

    private String userName;
    private String password;
    private String fullName;
    private String address;
    private int salary;

    private Crud crud;
    public Logic () throws SQLException {
        crud = new Crud();
    }

    public void doStart () throws SQLException {
        // create table
        // insert data
        // read data
        // update data
        // delete data

        Scanner userInput = new Scanner(System.in);
        Crud crud = new Crud();

        // for new class
        PreparedStatementCRUD psc = new PreparedStatementCRUD();

        int limit = 0;

        while (true) {
            System.out.println("\n=====Menu=====");
            System.out.println("Press 1: Insert Data");
            System.out.println("Press 2: Read Data");
            System.out.println("Press 3: Update Data");
            System.out.println("Press 4: Delete Data");
            System.out.println("Press 5: Exit\n");

            System.out.print("Enter Your Choice: ");
            int choice = 0;

            try {
                choice = userInput.nextInt();
            } catch (Exception e) {
                System.out.println("Invalid Input! --> Please take a Number");
                userInput.nextLine();
                limit ++;

                if (limit >= MAX_LIMIT) {
                    System.out.println("You have reached the Limit");
                    userInput.close();
                    return;
                }
                continue;
            }

            if (choice < 1 || choice > 5) {
                System.out.println("Invalid Input! --> Please take a value from 1 to 5");
                limit ++;

                if (limit >= MAX_LIMIT) {
                    System.out.println("You have reached the Limit");
                    userInput.close();
                    return;
                }
            }

            switch (choice) {
                case Insert_Data:
                    System.out.println("Insert Data");

                    System.out.print("Enter USERNAME: ");
                    userName = userInput.next();

                    System.out.print("Enter PASSWORD: ");
                    password = userInput.next();

                    userInput.nextLine();

                    System.out.print("Enter FULL NAME: ");
                    fullName = userInput.nextLine();

                    System.out.print("Enter ADDRESS: ");
                    address = userInput.nextLine();

                    System.out.print("Enter SALARY: ");
                    salary = userInput.nextInt();

                    EmployeeDTO employeeDTO = new EmployeeDTO(userName, password, fullName, address, salary);

                    Crud.insert(employeeDTO);
                    break;
                case Read_Data:
                    System.out.println("Read Data");

                    System.out.print("Enter USERNAME: ");
                    userName = userInput.next();

                    System.out.print("Enter PASSWORD: ");
                    String userPassword = userInput.next();

                    Crud.read(userName, userPassword);
                    break;
                case Update_Data:
                    System.out.println("Update Data");

                    System.out.print("Enter USERNAME: ");
                    userName = userInput.next();

                    System.out.print("Enter SALARY: ");
                    salary = userInput.nextInt();

                    Crud.update(userName, salary);
                    break;
                case Delete_Data:
                    System.out.println("Delete Data");

                    System.out.print("Enter USERNAME: ");
                    userName = userInput.next();

                    Crud.delete(userName);
                    break;
                case Exit:
                    System.out.println("Exit");
                    userInput.close();
                    return;
            }
        }
    }
}
