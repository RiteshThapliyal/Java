package DSA.Array_and_Hashing;

import java.util.Scanner;

public class Practice {

    public static void lognFunction(int num){
        for (int i = 1; i < num; i *= 2){
            System.out.println(i);
        }
    }

    public static void main(String[] args) {
        Scanner userInput = new Scanner(System.in);

        System.out.print("Enter any Number: ");
        int userInt = userInput.nextInt();

        lognFunction(userInt);
    }
}


/*
1

1 * 2 = 2

2 * 2 = 4

4 * 2 = 8

8 * 2 = 16
*/
