import java.util.Scanner;

public class Factorial_Program {
    public static void main(String[] args) {
        Scanner userInput = new Scanner(System.in);

        System.out.print("Enter any Number: ");
        int userInt = userInput.nextInt();

        int result = 1;
        for (int i = 1; i <= userInt; i++){
            result = result * i;
        }
        System.out.println("Factorial of Entered Number is: " + result);
    }
}
