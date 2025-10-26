//import java.util.Scanner;
//
//public class Test{
//    public static void main(String[] args) {
//        Scanner userInput = new Scanner(System.in);
//
//        System.out.print("Enter the Range of Pattern: ");
//        int intNum = userInput.nextInt();
//
//        for (int i = 1; i <= intNum; i++){
//            for (int j = 1; j <= intNum; j++){
//                if (j < 5 - i + 1 || i % 2 == 0){
//                    System.out.print(" ");
//                }
//                else {
//                    System.out.print("* ");
//                }
//            }
//            System.out.println();
//        }
//
//        for (int i = 1; i <= intNum; i++){
//            for (int j = 1; j <= intNum; j++){
//                if (j == 1 || j == intNum){
//                    System.out.print("@ ");
//                }
//                else {
//                    System.out.print("  ");
//                }
//            }
//            System.out.println();
//        }
//
//        for (int i = 1; i <= intNum; i++){
//            for (int j = 1; j <= intNum; j++){
//                if (j < 5 - i + 1 || i % 2 == 0){
//                    System.out.print(" ");
//                }
//                else {
//                    System.out.print("* ");
//                }
//            }
//            System.out.println();
//        }
//    }
//}

//import java.util.*;
//
//public class Test {
//
//    public static List<List<String>> groupAnagrams(String[] strs) {
//        Map<String, List<String>> map = new HashMap<>();
//
//        for (String s : strs) {
//            char[] arr = s.toCharArray();
//            Arrays.sort(arr);
//            String key = String.valueOf(arr);
//            if (!map.containsKey(key)) {
//                map.put(key, new ArrayList<>());
//            }
//            map.get(key).add(s);
//        }
//
//        return new ArrayList(map.values());
//    }
//
//    public static void main(String[] args) {
//        // Sample input
//        String[] strs = {"eat", "tea", "tan", "ate", "nat", "bat"};
//
//        // Grouping anagrams
//        List<List<String>> groupedAnagrams = groupAnagrams(strs);
//
//        // Printing the result
//        System.out.println(groupedAnagrams);
//    }
//}

// Online Java Compiler
// Use this editor to write, compile and run your Java code online


//import java.util.Scanner;
//
//class HelloWorld {
//
//    public static int reverseInt(int nums)
//    {
//        int rem = 0;
//        while (nums > 0)
//        {
//            rem = rem * 10 + nums % 10;
//            nums /= 10;
//        }
//        return rem;
//    }
//
//    public static void main(String[] args) {
//        Scanner userInput = new Scanner(System.in);
//
//        System.out.print("Enter any Number: ");
//        int userInt = userInput.nextInt();
//
//        int result;
//
//        if (userInt > 0){
//            result = reverseInt(userInt);
//            System.out.print(result);
//        }
//        else{
//            int negativeInt = -userInt;
//            result = -reverseInt(negativeInt);
//            System.out.print(result);
//        }
//    }
//}
//
//public class Test{
//    public static void main(String[] args) {
//        int[] intArray = {1,2,3,4,5,6,7};
//        int k = 3;
//        int length = intArray.length;
//
//        int[] newArray = new int[length];
//
//        int index = 0;
//
//        for (int i = k+1; i < length; i++){
//            newArray[index] = intArray[i];
//            index++;
//        }
//
//        for (int j = 0; j <= k; j++){
//            newArray[index] = intArray[j];
//            index++;
//        }
//
//        for (int i : newArray){
//            System.out.print((i) + " ");
//        }
//    }
//}

//import java.util.ArrayList;
//
//public class Test{
//
//    public static void rotateArray(int[] nums, int k){
//        ArrayList<Integer> arrayList = new ArrayList<Integer>();
//
//        for (int i = k + 1; i < nums.length; i++){
//            arrayList.add(nums[i]);
//        }
//
//        for (int j = 0; j <= k; j++){
//            arrayList.add(nums[j]);
//        }
//
//        System.out.println(arrayList);
//    }
//
//    public static void main(String[] args) {
//        int[] nums = {1,2,3,4,5,6,7};
//
//        int k = 3;
//
//        rotateArray(nums, k);
//    }
//}

//public class Test{
//    public static void main(String[] args) {
//        int[] nums = {1,2,3,4,5,6,7,8};
//        int k = 4;
//        int temp;
//
//        for (int i = 0; i <= k; i++){
//            temp = nums[i];
//            nums[i] = nums[k + i + 1];
//            nums[k + i + 1] = temp;
//        }
//
//        for (int i : nums){
//            System.out.print(i + " ");
//        }
//    }
//}

import java.util.Scanner;

public class Test{
    public static int LCM(int first , int second){
        int i = 1;
        while (i <= second){
            int factor = first * i;
            if (factor % second == 0){
                return factor;
            }
            i++;
        }
        return 0;
    }

public static void main(String[] args) {
    Scanner userInput = new Scanner(System.in);

    System.out.print("Enter First Number: ");
    int first = userInput.nextInt();

    System.out.print("Enter Second Number: ");
    int second = userInput.nextInt();

    int result = LCM(first , second);
    System.out.println(result);
}
}


































