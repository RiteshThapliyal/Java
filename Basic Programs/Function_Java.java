import java.util.Scanner;

public class Function_Java {

    public static int programProduct(int x, int y){
        return x * y;
    }

    public static void main(String[] args) {
        Scanner userInput = new Scanner(System.in);

        System.out.print("Enter any Number: ");
        int firstNum = userInput.nextInt();

        System.out.print("Enter another Number: ");
        int secondNum = userInput.nextInt();

        int result = programProduct(firstNum, secondNum);

        System.out.println("Multiplication of Entered Number is: " + result);
    }
}
