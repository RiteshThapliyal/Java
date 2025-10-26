/*
You are given an array (can be sorted or unsorted).
Your task is to find all the indices where a target element appears.
*/

package DSA.Array_and_Hashing.Array;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;

public class Searching_In_Array {

    public static ArrayList<Integer> indicesUsingLinearSearch(int[] userArray, int target){
        ArrayList<Integer> map = new ArrayList<>();

        for (int i = 0; i < userArray.length; i++){
            if (userArray[i] == target){
                map.add(i);
            }
        }

        return map;
    }

    public static ArrayList<Integer> indicesUsingBinarySearch(int[] userArray, int target){
        int left = 0;
        int right = userArray.length - 1;

        ArrayList<Integer> map = new ArrayList<>();

        while(left <= right){
            int mid = (left + right) / 2;

            if (target == userArray[mid]){
                map.add(mid);
                return map;
            }
            else if (target < userArray[mid]){
                right = mid - 1;
            }
            else{
                left = mid + 1;
            }
        }return null;
    }

    public static void main(String[] args) {

        // Linear Search for the Solution
        int[] userArray = {5, 1, 3, 5, 7, 5, 9};
        int target = 5;

        ArrayList<Integer> result = indicesUsingLinearSearch(userArray, target);

        if (result.isEmpty()){
            System.out.println("Element not Found");
        }
        else{
            System.out.print("Element Found at Index : " + result);
        }



//        --------------------------------------------------------------------------

        // Binary Search for the Solution

        Arrays.sort(userArray);

        ArrayList<Integer> answer = indicesUsingBinarySearch(userArray, target);

        if (result.isEmpty()){
            System.out.println("Element not Found");
        }
        else{
            System.out.print("Elements Found at Index : " + answer);
        }
    }
}
