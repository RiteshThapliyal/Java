// i dont know that this approach is good or not
// but i make this approach as i add elements of both two array element
// to the final array then make it sort.

public class Array_Merge_Two_sorted_Array {
    public static void main(String[] args) {

        int[] intArray1 = {8, 5, 2};
        int intArrayLength = intArray1.length;

        int[] intArray2 = {4, 1, 9};
        int intArray2Length = intArray2.length;

        int[] sortedArray = new int[intArrayLength + intArray2Length];

        // insert first array element in sortedArray
        int index = 0;
        for (int i = 0; i < intArray1.length; i++){
            sortedArray[i] = intArray1[i];
            index ++;
        }
        for (int j = 0; j < intArray2.length; j++){
            sortedArray[index] = intArray2[j];
            index ++;
        }

        // below code is to check the sortedArray gets the element or not
//        for (int k = 0; k < sortedArray.length; k++){
//            System.out.println(sortedArray[k]);
//        }

        // now the task is to sort the Array
        // i am using bubble sort
        for (int i = 0; i < sortedArray.length; i++){
            for (int j = 0; j < sortedArray.length - i - 1; j++){
                if (sortedArray[j] > sortedArray[j+1]){
                    int temp = sortedArray[j];
                    sortedArray[j] = sortedArray[j+1];
                    sortedArray[j+1] = temp;
                }
            }
        }

        // now the array is sorted
        for (int i : sortedArray){
            System.out.print(i + " ");
        }
    }
}
