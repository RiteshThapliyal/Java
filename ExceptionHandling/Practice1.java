/*
Write a program that asks for two number from user
divide them such that if there is any exception then
we need to handle it like ArithmeticException(divisible by zero).
Display an appropriate message.
*/

package ExceptionHandling;
import java.util.Scanner;

public class Practice1 {
    public static void main(String[] args) {
        Scanner userInput = new Scanner(System.in);

        System.out.print("Enter first Number: ");
        int firstNumber = userInput.nextInt();

        System.out.print("Enter second Number: ");
        int secondNumber = userInput.nextInt();

        try{
            int result = firstNumber / secondNumber;
            System.out.println("Division is: " + result);
        } catch (ArithmeticException exception){
            System.out.println(exception.getMessage());
        } finally {
            System.out.println("Input correct");
            userInput.close();
        }
    }
}
