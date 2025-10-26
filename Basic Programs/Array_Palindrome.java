public class Array_Palindrome {
    public static void main(String[] args) {
        int[] intArray = {2, 4, 6, 8, 10};

        int[] copyArray = new int[intArray.length];

        // code for copying the arrayElement to anotherArray
        for (int i = 0; i < intArray.length; i++){
            copyArray[i] = intArray[i];
        }

        // checking that the array copied or not
//        for (int i : copyArray){
//            System.out.print(i + " ");
//        }

        // this code is to reverse the original array
        for (int i = 0; i < intArray.length / 2; i++){
            int temp = intArray[i];
            intArray[i] = intArray[intArray.length - i - 1];
            intArray[intArray.length - i - 1] = temp;
        }

        // this code is to check the array is reversed or not
//        for (int i : intArray){
//            System.out.print(i + " ");
//        }

        int count = 0;
        for (int i = 0; i < intArray.length; i++){
            if (intArray[i] == copyArray[i]){
                count = 1;
            }
            else {
                count = 0;
            }
        }
        if (count == 1){
            System.out.println("Array is Palindrome");
        }
        else {
            System.out.println("Array is not Palindrome");
        }
    }
}
