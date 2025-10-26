import java.util.Scanner;

public class Armstrong_Number {
    public static int digitCount(int x) {
        int count = 0, rem;
        while (x > 0) {
            rem = x % 10;
            count++;
            x /= 10;
        }
        return count;
    }

    public static void main(String[] args) {
        Scanner userInput = new Scanner(System.in);

        System.out.print("Enter any Number: ");
        int userInt = userInput.nextInt();

        int store = userInt;
        int numDigit = digitCount(userInt);

        // System.out.println("value of function: " + numDigit); ---> this is to check
        // the result coming from function

        int rem, sum = 0;
        while (userInt > 0) {
            rem = userInt % 10;
            sum = sum + (int) Math.pow(rem, numDigit);
            userInt /= 10;
        }

        if (store == sum) {
            System.out.println("Entered Number is Armstrong Number");
        } else {
            System.out.println("Entered Number is Not Armstrong Number");
        }

    }
}
