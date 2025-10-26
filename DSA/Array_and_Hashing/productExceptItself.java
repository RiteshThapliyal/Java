package DSA.Array_and_Hashing;

public class productExceptItself {
    public static int[] product(int[] nums){
        int lengthOfNums = nums.length;
        int[] productOfNums = new int[lengthOfNums];

        productOfNums[0] = 1;
        for (int i = 1; i < lengthOfNums; i++) {
            productOfNums[i] = productOfNums[i - 1] * nums[i - 1];
        }

        int rightProduct = 1;
        for (int i = lengthOfNums - 1; i >= 0; i--) {
            productOfNums[i] *= rightProduct;
            rightProduct *= nums[i];
        }

        return productOfNums;
    }

    public static void main(String[] args) {
        int[] nums = {1,2,3,4};
        for (int i : product(nums)){
            System.out.print(i + " ");
        }
    }
}
