// Two Sum Problem

package Practice;

import java.util.HashMap;
import java.util.HashSet;

public class LeetCode_4 {

    public static int[] twoSum(int[] nums, int target){
        HashMap<Integer, Integer> map = new HashMap<>();

        for (int i = 0; i < nums.length; i++){
            int x = target - nums[i];

            if (map.containsKey(x)){
                return new int[] {map.get(x), i};
            }

            map.put(nums[i], i);
        }
        return new int[] {0, 0};
    }

    public static void main(String[] args) {
        int[] nums = {2, 7, 11, 15};
        int target = 30;

        for (int i : twoSum(nums, target)){
            System.out.println(i);
        }
    }



// solved problem using hashset


//    public static int[] twoSum(int[] nums, int target){
//        HashSet<Integer> trap = new HashSet();
//        for (int i = 0; i < nums.length; i++){
//            int x = target - nums[i];
//
//            if (trap.contains(x)){
//                return new int[]{x, nums[i]};
//            }
//            trap.add(nums[i]);
//        }
//        return new int[]{0, 0};
//    }

//    public static void main(String[] args) {
//        int[] nums = {1,2,3,4};
//        int target = 6;
//
//        for (int i : twoSum(nums, target)){
//            System.out.print(i + " ");
//        }
//    }
}
