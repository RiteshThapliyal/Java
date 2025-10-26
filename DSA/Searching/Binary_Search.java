// This program is all about testing the different implementation of Binary Search

package DSA.Searching;

import java.util.Scanner;

public class Binary_Search {

    public static int bubbleSort(int[] arr, int data){
        int[] array = sort(arr);

        int left = 0, right = array.length - 1;

        while (left <= right){
            int mid = (left + right) / 2;
            if (data == array[mid]){
                return mid;
            }
            else if(data < array[mid]){
                right = mid - 1;
            }
            else{
                left = mid + 1;
            }
        }
        return -1;
    }

    public static int[] sort(int[] arr){
        for (int i = 0; i < arr.length - 1; i++){
            for (int j = 0; j < arr.length - i - 1; j++){
                if (arr[j] > arr[j + 1]){
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }
        return arr;
    }

    public static void main(String[] args) {
        Scanner userInput = new Scanner(System.in);
        int[] arr = { 64, 34, 25, 12, 22, 11, 90 };

        System.out.print("Enter the Element you want to Search: ");
        int searchInput = userInput.nextInt();

        if (searchInput < 0){
            System.out.println("Negative Number is Invalid");
            return;
        }

        int result = bubbleSort(arr, searchInput);

        if (result == -1){
            System.out.println("Element is not present in the Array");
        }
        else{
            System.out.println("Element is present in Array at Index: " + result);
        }
    }
}
