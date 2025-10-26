import java.util.Scanner;

public class Swap_two_Numbers {
    public static void main(String[] args) {
        Scanner userInput = new Scanner(System.in);

        System.out.print("Enter First Number: ");
        int firstInt = userInput.nextInt();

        System.out.print("Enter Second Number: ");
        int secondInt = userInput.nextInt();

        System.out.println("Before swap First Number: " + firstInt);
        System.out.println("Before swap Second Number: " + secondInt);

        int store = firstInt;
        firstInt = secondInt;
        secondInt = store;

        System.out.println();

        System.out.println("After swap First Number: " + firstInt);
        System.out.println("After swap Second Number: " + secondInt);
    }
}
