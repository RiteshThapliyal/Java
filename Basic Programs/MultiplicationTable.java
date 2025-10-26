import java.util.Scanner;

public class MultiplicationTable {

    public static void multiplicationTable(int x) {
        for (int i = 1; i <= 10; i++){
            System.out.println(x + " * " + i + " = " + x * i);
        }
    }

    public static void main(String[] args) {
        Scanner userInput = new Scanner(System.in);

        System.out.print("Enter the Number of Table you need: ");
        int intNum = userInput.nextInt();

        multiplicationTable(intNum);
    }
}
