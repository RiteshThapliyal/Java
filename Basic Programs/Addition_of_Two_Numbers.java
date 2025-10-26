import java.util.Scanner;

public class Addition_of_Two_Numbers {
    public static void main(String[] args) {

        Scanner user_input = new Scanner(System.in);

        System.out.print("Enter First Number: ");
        int firstNum = user_input.nextInt();

        System.out.print("Enter Second Number: ");
        int secondNum = user_input.nextInt();

        // this line is to check this way is also well or not.
        // System.out.println(firstNum + secondNum);

        int result = firstNum + secondNum;
        System.out.print("Addition of Entered Two Numbers: " + result);
    }
}
