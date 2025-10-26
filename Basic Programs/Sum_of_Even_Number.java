import java.util.Scanner;

public class Sum_of_Even_Number {
    public static void main(String[] args) {
        Scanner userInput = new Scanner(System.in);

        System.out.print("Enter any Positive Number: ");
        int userInt = userInput.nextInt();

        if (userInt <= 0){
            System.out.println("Invalid Input");
            System.exit(0);
        }

        int sum = 0;
        for (int i = 1; i <= userInt; i++){
            if (i % 2 != 0){
                continue;
            }
            else {
                sum += i;
            }
        }
        System.out.println("Sum of all Even Numbers from 1 to Entered Number: " + sum);
    }
}
