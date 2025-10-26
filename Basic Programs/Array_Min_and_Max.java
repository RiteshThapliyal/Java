public class Array_Min_and_Max {
    public static void main(String[] args) {
        int[] intArray = {2, 5, 8, 1, 4};

        int arrayMax = intArray[0];
        int arrayMin = intArray[0];

        for (int i = 0; i < intArray.length; i++){
            if (arrayMax < intArray[i]){
                arrayMax = intArray[i];
            }

            if (arrayMin > intArray[i]){
                arrayMin = intArray[i];
            }
        }

        System.out.println("Greatest Element in Array: " + arrayMax);
        System.out.println("Smallest Element in Array: " + arrayMin);
    }
}
