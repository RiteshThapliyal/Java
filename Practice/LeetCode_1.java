// Problem 1 : Contains Dublicate

package Practice;

import java.util.HashSet;

public class LeetCode_1 {

    public static boolean containsDuplicate(int[] Array){
        HashSet<Integer> intValue = new HashSet<>();

        for (int i = 0; i < Array.length; i++){
            if (intValue.contains(Array[i])){
                return true;
            }
            intValue.add(Array[i]);
        }
        return false;
    }

    public static void main(String[] args) {

        int[] userArray = {1,2,3,4,1};

        System.out.println(containsDuplicate(userArray));
    }
}
