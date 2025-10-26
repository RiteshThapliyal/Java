// Pattern 2

// * * * * *
//   * * * *
//     * * *
//       * *
//         *

import java.util.Scanner;

public class Pattern_2 {
    public static void main(String[] args) {
        Scanner userInput = new Scanner(System.in);

        System.out.print("Enter any Number: ");
        int userInt = userInput.nextInt();

        for (int row = 1; row <= userInt; row++){
            for (int col = 1; col <= userInt; col++){
                if (col < row){
                    System.out.print("  ");
                }
                else{
                    System.out.print("* ");
                }
            }
            System.out.println();
        }
    }
}
