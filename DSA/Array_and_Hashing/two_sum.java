package DSA.Array_and_Hashing;
import java.util.HashMap;

public class two_sum {
    static int[] twoSum(int[] intArray, int target){
        HashMap<Integer, Integer> value = new HashMap<Integer, Integer>();
        int y;
        int[] storeArray = new int[2];
        for (int i = 0; i < intArray.length; i++){
            y = target - intArray[i];
            if (!value.containsKey(y)){
                value.put(intArray[i], i);
            }
            else {
                storeArray[0] = value.get(y);
                storeArray[1] = i;
                return storeArray;
            }
        }
        return storeArray;
    }
    public static void main(String[] args) {
        int[] intArray = {3, 1, 5, 3, 4};
        int target = 7;
        for (int i : twoSum(intArray, target)){
            System.out.println(i);

        }
    }
}
