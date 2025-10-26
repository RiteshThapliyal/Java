package Array;

public class ArrayBasics {
    public static void main(String[] args) {
        // Array Basics

//        1) Array Initialization and Declaration
        int[] arr = {1,2,3,4,5};

        int[] intArray = new int[5];

        intArray[0] = 1;
        intArray[1] = 2;
        intArray[2] = 3;
        intArray[3] = 4;
        intArray[4] = 5;

//        Printing Value of Array

//        1) Via for each loop
        for (int i : intArray){
            System.out.print(i + " ");
        }

        System.out.println();

//        2) Via for loop
        for (int i = 0; i < arr.length; i++){
            System.out.print(arr[i] + " ");
        }

        System.out.println();
//        ---------------------------------------------
//        Insertion or Updating the Array Value

        intArray[0] = 10;
        System.out.println(intArray[0]);


//        ----------------------------------------------
//        Deletion of Array Element

//        Best way of doing this is create new array with
//        size (n-1) to delete array element, and free size n Array.

//        Example

        int[] prototype = {10, 20, 30, 40, 50};

//        delete the 2nd element in the array

    }
}