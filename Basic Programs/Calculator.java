import java.util.Scanner;

public class Calculator {
    public static void main(String[] args) {
        Scanner userInput = new Scanner(System.in);

        System.out.println("Calculator Options Below");
        System.out.println("1 -> Addition");
        System.out.println("2 -> Subtraction");
        System.out.println("3 -> Multiplication");
        System.out.println("4 -> Division");

        System.out.print("Enter Option: ");

        int userInt = userInput.nextInt();

        switch (userInt){
            case 1:
                System.out.print("Enter First Number: ");
                int addInt1 = userInput.nextInt();
                System.out.print("Enter Second Number: ");
                int addInt2 = userInput.nextInt();
                int sumResult = addInt1 + addInt2;
                System.out.println("Addition of Entered Two Numbers: " + sumResult);
                break;

            case 2:
                System.out.print("Enter First Number: ");
                int subtractInt1 = userInput.nextInt();
                System.out.print("Enter Second Number: ");
                int subtractInt2 = userInput.nextInt();
                int subtractResult = subtractInt1 - subtractInt2;
                System.out.println("Subtraction of Entered Two Numbers: " + subtractResult);
                break;

            case 3:
                System.out.print("Enter First Number: ");
                int multiplyInt1 = userInput.nextInt();
                System.out.print("Enter Second Number: ");
                int multiplyInt2 = userInput.nextInt();
                int multiplyResult = multiplyInt1 * multiplyInt2;
                System.out.println("Multiplication of Entered Two Numbers: " + multiplyResult);
                break;

            case 4:
                System.out.print("Enter Nominator: ");
                int divideInt1 = userInput.nextInt();
                System.out.print("Enter Denominator: ");
                int divideInt2 = userInput.nextInt();

                if (divideInt2 == 0){
                    System.out.println("Division not Possible");
                    break;
                } else {
                    int divideResult = divideInt1 / divideInt2;
                    System.out.println("Division of Entered Two Numbers: " + divideResult);
                    break;
                }

            default:
                System.out.println("Invalid Input");
        }
    }
}
