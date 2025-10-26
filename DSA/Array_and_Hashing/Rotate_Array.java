package DSA.Array_and_Hashing;
import java.util.ArrayList;

//public class Rotate_Array {
//    public static void main(String[] args) {
//        ArrayList<Integer> listOfElements = new ArrayList<>();
//
//        int[] nums = {1,2,3,4,5,6,7,8};
//        int k = 1;
//        k = k%nums.length;
//
//        for (int i = k+1; i < nums.length; i++){
//            listOfElements.add(nums[i]);
//        }
//        for (int j = 0; j <= k; j++){
//            listOfElements.add(nums[j]);
//        }
//
//        System.out.println(listOfElements);
//    }
//}

//public class Rotate_Array{

//    public static void rotate(int[] nums, int k){
//
//        StringBuilder listOfElements = new StringBuilder();
//        for (int i = k+1; i < nums.length; i++){
//            listOfElements.append(nums[i]);
//            listOfElements.append(",");
//        }
//        for (int j = 0; j <= k; j++){
//            listOfElements.append(nums[j]);
//            if (j < k){
//                listOfElements.append(",");
//            }
//        }
//
//        listOfElements.insert(0, "[");
//        listOfElements.append("]");
//
//        System.out.println(listOfElements);
//    }

//    public static void main(String[] args) {
//        int[] nums = {1,2,3,4,5,6,7};
//        int k = 3;

    //    rotate(nums, k);

//        for (int i : rotate(nums, k)){
//            System.out.print(i + " ");
//        }

        //        ArrayList<Integer> listOfElements = new ArrayList<>();
//
//        for (int i = k+1; i < nums.length; i++){
//            listOfElements.add(nums[i]);
//        }
//        for (int j = 0; j <= k; j++){
//            listOfElements.add(nums[j]);
//        }
//    }
//}

//public class Rotate_Array {

//    public static int[] arrayRotate (int[] arr, int k) {
//        int[] rotate = new int[arr.length];
//
//        int n = arr.length;
//        int count = 0;
//        for (int i = n - k; i < n; i++) {
//            rotate[count] = arr[i];
//            count ++;
//        }
//
//        for (int i = 0; i < n - k; i++) {
//            rotate[count] = arr[i];
//            count ++;
//        }
//
//        return rotate;
//    }

//    public static void main(String[] args) {
//        int[] arr = {1,2,3,4,5,6,7};    // ----> Expected Output = 5,6,7,1,2,3,4
//        int k = 3;

//        arrayRotate(arr, k);
//        for (int i : arrayRotate(arr, k)) {
//            System.out.print (i + " ");
//        }
//    }
//}

public class Rotate_Array {

    public static int[] rotate (int[] arr, int start, int end) {
        for (int i = start, j = end - 1; i < j; i++, j--){
            int temp = arr[i];
            arr[i] = arr[j];
            arr[j] = temp;
        }
        return arr;
    }

    public static int[] rightRotate (int[] arr, int k) {
        int length = arr.length;
        rotate(arr, length - k, length);
        rotate(arr, 0, length-k);
        rotate(arr, 0, length);

        return arr;
    }

    public static void main(String[] args) {
        int[] arr = {1,2,3,4,5,6,7};
        int k = 3;

//        rightRotate(arr, k);
        for (int i : rightRotate(arr, k)) {
            System.out.print (i + " ");
        }
    }
}




















































