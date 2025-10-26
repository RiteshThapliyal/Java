public class Array_Sort {
    public static void main(String[] args) {
        int[] intArray = {3, 1, 9, 6, 5};

        // Insertion Sort
        for (int i = 1; i < intArray.length; i++){
            int store = intArray[i];
            int j = i - 1;
            while (j >= 0 && intArray[j] > store){
                intArray[j + 1] = intArray[j];
                j --;
            }
            intArray[j + 1] = store;
        }
        for (int i : intArray){
            System.out.print(i + " ");
        }
    }
}
