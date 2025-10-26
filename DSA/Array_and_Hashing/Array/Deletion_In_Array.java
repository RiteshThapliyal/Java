

//  NOTE : THIS METHOD WORKS ON INDIVIDUAL ARRAY NOT IN A SINGLE ARRAY
//  FOR INDIVIDUAL ARRAY LOGIC MAY DIFFERENT LITTLE BIT.

/*
Deletion of Element at Beginning
Deletion of Element at Given Index
Deletion of Element at Ending

I use shifting approach in which i shift all the array value
to i = i + 1 (till it hits to the max length) to avoid
ArrayOutOfBoundException.
*/


package DSA.Array_and_Hashing.Array;

import java.util.Scanner;

public class Deletion_In_Array {

    public static int[] deleteAtBeginning(int[] nums){
        for (int i = 0; i < nums.length; i++){
            if (i == nums.length - 1){
                break;
            }
            nums[i] = nums[i + 1];
        }

        return nums;
    }

    public static int[] deletionAtGivenIndex(int[] nums, int index){
        for (int i = index; i < nums.length; i++){
            if (i == nums.length - 1){
                break;
            }
            nums[i] = nums[i + 1];
        }

        return nums;
    }

    public static int[] deletionAtEnd(int[] nums){
        return nums;
    }





    public static void main(String[] args) {
        int[] userArray = new int[]{1,2,3,4,5};

//        '''''''''''''''''''''''''''''''''''''''''''''''''''''''''''''''''''''''''''''''''
//        DELETION AT BEGINNING

        int[] result = deleteAtBeginning(userArray);
        for (int i = 0; i < result.length - 1; i++){
            System.out.print(result[i] + " ");
        }

        System.out.println();    // new line between results

//        -------------------------------------------------  (I can write print statement in both ways due to Objects
//                                                            in java passes the reference of original array

//        deleteAtBeginning(userArray);
//        for (int i = 0; i < userArray.length - 1; i++){        // actual array was also changed
//            System.out.print(userArray[i] + " ");
//        }

//        '''''''''''''''''''''''''''''''''''''''''''''''''''''''''''''''''''''''''''''''''

//        DELETION AT GIVEN POSITION
        int[] anotherArray = new int[]{1,2,3,4,5};

        Scanner userInput = new Scanner(System.in);
        System.out.print("Enter the Index: ");
        int index = userInput.nextInt();

//        deletionAtGivenIndex(userArray, index);          // Method Call

        int[] resultAtAnyIndex = deletionAtGivenIndex(anotherArray, index);
//
        for (int i = 0; i < resultAtAnyIndex.length - 1; i++){
            System.out.print(resultAtAnyIndex[i] + " ");
        }

        System.out.println();    // new line between results


//        '''''''''''''''''''''''''''''''''''''''''''''''''''''''''''''''''''''''''''''''''

//            DELETION AT END

        int[] endArray = new int[]{1,2,3,4,5};

        int[] resultOfEnd = deletionAtEnd(endArray);

        for (int i = 0; i < resultOfEnd.length - 1; i++){
            System.out.print(resultOfEnd[i] + " ");
        }
    }
}
