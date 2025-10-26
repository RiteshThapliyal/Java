package Strings;

import java.util.Scanner;

public class Permutation {

    public static boolean checkPermutation(String s1, String s2){
        if (s1.length() != s2.length()){
            return false;
        }

        int[] intArray = new int[256];
        for (int i = 0; i < s1.length(); i++){
            intArray[s1.charAt(i)]++;
            intArray[s2.charAt(i)]--;
        }

        for (int i = 0; i < 256; i++){
            if (intArray[i] != 0){
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        Scanner userInput = new Scanner(System.in);

        System.out.print("Enter First String: ");
        String firstString = userInput.nextLine();


        System.out.print("Enter Second String: ");
        String secondString = userInput.nextLine();

        if (checkPermutation(firstString, secondString)){
            System.out.println("Permutation");
        } else {
            System.out.println("Not Permutation");
        }
    }
}
