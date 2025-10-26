package Strings;

public class Basic {
    public static void main(String[] args) {
        String str = "Ritesh Thapliyal";
        System.out.println(str);

        int strLength = str.length();   // to get the length of the string
        System.out.println("Length of String: " + strLength);

        System.out.println(str.charAt(7));  // to check the character at given index

        System.out.println(str.indexOf("T"));  // to check the index of given character

        System.out.println(str.contains("Thap"));

        System.out.println(str.startsWith("Ri"));

        System.out.println("abc"+12+2);
    }
}
