// Pattern 5

// *
// * *
// * * *
// * * * *
// * * *
// * *
// *

import java.util.Scanner;

public class Pattern_5 {
    public static void main(String[] args) {
        Scanner userInput = new Scanner(System.in);

        System.out.print("Enter any Number: ");
        int userInt = userInput.nextInt();

        int ptr = 1;
        for (int row = 1; row <= userInt*2-1; row++){
            for (int col = 1; col <= ptr; col++){
                System.out.print("* ");
            }
            if (row < userInt){
                ptr ++;
            }
            else {
                ptr --;
            }
            System.out.println();
        }
    }
}
