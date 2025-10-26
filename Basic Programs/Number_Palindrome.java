import java.util.Scanner;

public class Number_Palindrome {
    public static void main(String[] args) {
        Scanner userInput = new Scanner(System.in);

        System.out.print("Enter any Number: ");
        int userInt = userInput.nextInt();

        int store = userInt;

        int rem = 0;
        while (userInt > 0){
            rem = rem * 10 + userInt % 10;
            userInt /= 10;
        }

        // these lines are for checking the value of individual variable.
        // System.out.println("value of Rem: " + rem);
        // System.out.println("value of Store: " + store);

        if (rem == store){
            System.out.println("Entered Number is Palindrome");
        } else {
            System.out.println("Entered Number is not Palindrome");
        }
    }
}
