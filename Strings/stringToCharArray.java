package Strings;

import java.util.Scanner;

public class stringToCharArray {
    public static void main(String[] args) {
//        Scanner userInput = new Scanner(System.in);

        String name = "Ritesh";

        // toCharArray() ----> convert string into char array
        char[] charName = name.toCharArray();
        System.out.println(charName);

        System.out.println(charName[0]); // --> proof that string converted to char

        // but if we want to convert back char array to string
        String newName = new String(charName);
        System.out.println(newName);
    }
}
