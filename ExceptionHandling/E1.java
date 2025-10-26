package ExceptionHandling;

import java.util.Scanner;

public class E1 {
    public static int Calculate(int a, int b) {
        if (b == 0){
            throw new ArithmeticException("Arithmetic Exception: / by zero");
        }
        else{
            return a / b;
        }
    }

    public static void main(String[] args){
        try{
            Scanner userInput = new Scanner(System.in);

            System.out.println("Enter any Number: ");
            int firstValue = userInput.nextInt();

            System.out.println("Enter any Number: ");
            int secondValue = userInput.nextInt();

            int result = Calculate(firstValue, secondValue);
            System.out.println(result);
        }
        catch (ArithmeticException e) {
            System.out.println(e.getMessage());
        }
    }
}
