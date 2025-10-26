import java.util.Scanner;

public class Multiplication_of_FloatNumber {
    public static void main(String[] args) {
        Scanner user_input = new Scanner(System.in);

        System.out.print("Enter First Number: ");
        float firstNum = user_input.nextFloat();

        System.out.print("Enter Second Number: ");
        float secondNum = user_input.nextFloat();

        float result = firstNum  * secondNum;
        System.out.println("Multiplication of Two Numbers: " + result);
    }
}
