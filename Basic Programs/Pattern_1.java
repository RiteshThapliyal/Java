// Pattern 1

// *
// * *
// * * *
// * * * *
// * * * * *

import java.util.Scanner;

public class Pattern_1 {
    public static void main(String[] args) {
        Scanner userInput = new Scanner(System.in);

        System.out.print("Enter any Number: ");
        int userInt = userInput.nextInt();

        for (int i = 1; i <= userInt; i++){
            for (int j = 1; j <= i; j++){
                System.out.print("* ");
            }
            System.out.println();
        }
    }
}
