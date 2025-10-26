import java.util.Scanner;

public class sumOfDigit_Integer {
    public static void main(String[] args) {
        Scanner userInput = new Scanner(System.in);

        System.out.print("Enter any Number: ");
        int userInt = userInput.nextInt();

        int rem = 0, sum = 0;

        while (userInt > 0){
            rem = userInt % 10;
            sum = sum + rem;
            userInt /= 10;
        }
        System.out.println("Sum of Digit of Integer Entered: " + sum);
    }
}
