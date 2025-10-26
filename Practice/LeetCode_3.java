// Median of Two Sorted Array

package Practice;

import java.util.Arrays;

public class LeetCode_3 {

    public static double calculateMedian(int[] passedArray){
        int left = 0;
        int lengthOfPassedArray = passedArray.length;
        int right = lengthOfPassedArray - 1;

        int midValue = (left + right) / 2;

        if (passedArray.length % 2 == 0){
            double result = (double) (passedArray[midValue] + passedArray[midValue + 1]) / 2;
            return result;
        }
        else{
            return passedArray[midValue];
        }
    }

    public static void medianOfTwoSortedArray(int[] first, int[] second){
        int lengthOfFirst = first.length;
        int lengthOfSecond = second.length;

        int[] mergedArray = new int[lengthOfFirst + lengthOfSecond];

        int index = 0;

        for (int i = 0; i < first.length; i++){
            mergedArray[i] = first[i];
            index ++;
        }

        for (int i = 0; i < second.length; i++){
            mergedArray[index] = second[i];
            index ++;
        }

        Arrays.sort(mergedArray);

        System.out.println(calculateMedian(mergedArray));
    }

    public static void main(String[] args) {
        int[] firstArray = {1,3,5,7,9};

        int[] secondArray = {2,4,6,8,10};

        medianOfTwoSortedArray(firstArray, secondArray);
    }
}
