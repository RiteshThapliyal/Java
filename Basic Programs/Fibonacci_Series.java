import java.util.Scanner;

public class Fibonacci_Series {
    public static void main(String[] args) {
        Scanner userInput = new Scanner(System.in);

        System.out.print("Enter the Length of the Series: ");
        int userInt = userInput.nextInt();

        if (userInt <= 0){
            System.out.println("Invalid Input");
        }

        int digitOne = 0;
        int digitTwo = 1;

        for (int digit = 1; digit <= userInt; digit++){
            if (digit > 2){
                int digitThree = digitOne + digitTwo;
                digitOne = digitTwo;
                digitTwo = digitThree;
                System.out.println(digitThree);
            }

            if (digit == 1){
                System.out.println(digitOne);
            }
            if (digit == 2){
                System.out.println(digitTwo);
            }
        }
    }
}
