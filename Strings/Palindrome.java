package Strings;

import java.util.Locale;
import java.util.Scanner;

// using method
//public class Palindrome {
//    public static boolean checkPalindrome(String str){
//        str = str.replaceAll("[^a-zA-Z0-9]", "").toLowerCase();
//        int length = str.length();
//
//        for (int i = 0; i < length/2; i++){
//            if (str.charAt(i) != str.charAt(length - i - 1)){
//                return false;
//            }
//        }
//        return true;
//    }
//    public static void main(String[] args) {
//        Scanner userInput = new Scanner(System.in);
//
//        System.out.print("Enter any String: ");
//        String userString = userInput.nextLine();
//
//        if (checkPalindrome(userString)){
//            System.out.println("Palindrome");
//        } else{
//            System.out.println("Not Palindrome");
//        }
//    }
//}


public class Palindrome {
    public static void main(String[] args) {
        Scanner userInput = new Scanner(System.in);

        System.out.print("Enter any String: ");
        String userString = userInput.nextLine();

        userString = userString.replaceAll("[^a-zA-Z0-9]", "").toLowerCase();
        int length = userString.length();

        for (int i = 0; i < length/2; i++){
            if (userString.charAt(i) != userString.charAt(length - i - 1)){
                System.out.println("Not Palindrome");
                return;
            }
        }
        System.out.println("Palindrome");
    }
}
