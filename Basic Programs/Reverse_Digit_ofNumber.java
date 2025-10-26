import java.util.Scanner;

public class Reverse_Digit_ofNumber {
    public static void main(String[] args) {
        Scanner userInput = new Scanner(System.in);

        System.out.print("Enter any Number: ");
        int userInt = userInput.nextInt();

        int rem = 0;
        while (userInt > 0){
            rem = rem * 10 + userInt % 10;
            userInt /= 10;
        }
        System.out.println("Reverse of Entered Number: " + rem);
    }
}
