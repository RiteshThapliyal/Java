public class Array_Reverse {
    public static void main(String[] args) {

//        Method 1
//        by using new array

        int[] intArray = {2, 5, 7, 9, 12};
        int length = intArray.length;

        int[] revIntArray = new int[length];

        for (int i = 0; i < intArray.length; i++){
            revIntArray[i] = intArray[length - i - 1];
        }

        for (int j : revIntArray){
            System.out.print(j + " ");
        }

        // new line between both code output
        System.out.println();

//        Method 2
//        by same array

        int[] userArray = {2, 5, 7, 9, 12};
        int arrayLength = intArray.length;

        for (int i = 0; i < arrayLength / 2; i++){
            int temp = userArray[i];
            userArray[i] = userArray[length - i - 1];
            userArray[length - i - 1] = temp;
        }

        for (int j : userArray) {
            System.out.print(j + " ");
        }


        // just for practice and better readable code

        // int[] userArray = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};

        System.out.println("Original Array");
        for (int i = 0; i < userArray.length; i++){
            System.out.print(userArray[i] + " ");
        }

        System.out.println();

        for (int i = 0; i < userArray.length / 2; i++){
            int temp = userArray[i];
            userArray[i] = userArray[userArray.length - i - 1];
            userArray[userArray.length - i - 1] = temp;
        }

        System.out.println("Reversed Array");
        for (int i : userArray){
            System.out.print(i + " ");
        }

//      METHOD - 3

        int[] nums = {1,2,3,4,5,6,7,8};

        int left = 0;
        int right = nums.length - 1;

        while (left < right){
            int temp = nums[left];
            nums[left] = nums[right];
            nums[right] = temp;
            left ++;
            right --;
        }

        for (int i : nums){
            System.out.print(i + " ");
        }
    }
}
