package ExceptionHandling;

import java.util.Scanner;

public class E_Handling1 {
    public static void main(String[] args) {
        Scanner userInput = new Scanner(System.in);

        System.out.print("Enter First Value: ");
        int firstNumber = userInput.nextInt();

        System.out.print("Enter Second Value: ");
        int secondNumber = userInput.nextInt();

        try{
            System.out.println("Addition of Entered Value is: " + firstNumber + secondNumber);
        } catch (NumberFormatException exception) {
            System.out.println("Enter Integer.");
        }
    }
}
