// Pattern 4

//         *
//       * *
//     * * *
//   * * * *
// * * * * *

import java.util.Scanner;

public class Pattern_4 {
    public static void main(String[] args) {
        Scanner userInput = new Scanner(System.in);

        System.out.print("Enter any Number: ");
        int userInt = userInput.nextInt();

        for (int row = 1; row <= userInt; row++){
            for (int col = 1; col <= userInt; col++){
                if (col < userInt - row + 1){
                    System.out.print("  ");
                }
                else {
                    System.out.print("* ");
                }
            }
            System.out.println();
        }
    }
}
