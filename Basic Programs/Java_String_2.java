import java.util.Scanner;

public class Java_String_2 {
    public static void main(String[] args) {
        Scanner userInput = new Scanner(System.in);

        System.out.print("Enter any String: ");
        String userStr1 = userInput.next();

        System.out.print("Enter another String: ");
        String userStr2 = userInput.next();

        // this is to concatenate the entered string
        System.out.println(userStr1 + " " + userStr2);

        // this is to convert string uppercase
        System.out.printf("%S %S", userStr1, userStr2);
    }
}
