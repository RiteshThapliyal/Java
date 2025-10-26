package DSA.Array_and_Hashing;

import java.util.Arrays;

public class Anagram {
    static boolean anagram(String s, String t){
        char[] sArray = s.toCharArray();
        char[] tArray = t.toCharArray();

        Arrays.sort(sArray);
        Arrays.sort(tArray);

        String sString = new String(sArray);
        String tString = new String(tArray);

        if (sString.equals(tString)){
            return true;
        }
        else {
            return false;
        }
    }

    public static void main(String[] args) {
        String s = "ritesh";
        String t = "hseyir";
        System.out.println(anagram(s, t));
    }
}
