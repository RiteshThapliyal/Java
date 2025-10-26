import java.util.HashSet;

// Time Complexity : O(n)
// Space Complexity : O(n)

public class dublicate_Element {

    static boolean dublicateCheck(int[] nums){

//        approach fails

//        int index = 0;
//        for (int i = index + 1; i < nums.length; i++){
//            if (nums[index] == nums[i]){
//                return true;
//            }
//            if (i >= nums.length - 1){
//                index ++;
//            }
//        }
//        return false;

//        logic with use of hashmap
        HashSet <Integer> check = new HashSet<Integer>();

        for (int num : nums){
            if (check.contains(num)){
                return true;
            }
            check.add(num);
        }
        return false;
    }
    public static void main(String[] args) {

        int[] nums = {1, 3, 4, 6};

        System.out.print(dublicateCheck(nums));
    }

    public static class Anagram {
    }
}
