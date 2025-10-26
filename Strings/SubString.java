package Strings;

import java.util.Scanner;

public class SubString {
    public static void printSubString (String str) {
        for (int i = 0; i < str.length(); i++){
            for (int j = i; j < str.length(); j++){
                System.out.println(str.substring(i, j+1));
            }
        }
    }

    // It becomes more efficient using : String Buffer

    public static void printSubString2 (String str){
        for (int i = 0; i < str.length(); i++){
            StringBuffer sb = new StringBuffer();
            for (int j = i; j < str.length(); j++){
                sb.append(str.charAt(j));
                System.out.println(sb);
            }
        }
    }
    public static void main(String[] args) {
        Scanner userInput = new Scanner(System.in);

        System.out.print("Enter any String: ");
        String str = userInput.nextLine();

        printSubString(str);
        printSubString2(str);
    }
}
