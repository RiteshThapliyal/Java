import java.util.Scanner;

public class Java_Math_Lib_1 {
    public static void main(String[] args) {

        Scanner userInput = new Scanner(System.in);

        // area of circle
        System.out.print("Enter the Radius: ");
        double userRadius = userInput.nextDouble();
        System.out.println("Area of Circle: " + Math.PI * userRadius * userRadius);

        // circumference of circle
        System.out.println("Circumference of Circle: " + 2 * Math.PI * userRadius);
    }
}
