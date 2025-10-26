package DSA.Array_and_Hashing.Array;

import java.util.Scanner;

public class Array_Insertion {

    public static int[] insertAtBeginning(int[] nums, int Element){
        int[] constructArray = new int[nums.length + 1];
        int index = 0;

        constructArray[index] = Element;

        for (int i = 0; i < nums.length; i++) {
            constructArray[index + 1] = nums[i];
            index++;
        }

        return constructArray;
    }

    public static int[] insertAtMid(int[] nums, int Element, int location){
        int[] constructArray = new int[nums.length + 1];
        int index = 0;

        for (int i = 0; i < location; i++){
            constructArray[i] = nums[i];
            index ++;
        }

        constructArray[location] = Element;

        for (int i = location + 1; i < constructArray.length; i++){
            constructArray[i] = nums[index];
            index ++;
        }

        return constructArray;
    }

    public static int[] insertAtEnd(int[] nums, int Element){
        int[] constructArray = new int[nums.length + 1];

        for (int i = 0; i < nums.length; i++){
            constructArray[i] = nums[i];
        }

        constructArray[nums.length] = Element;

        return constructArray;
    }

    public static void main(String args[]){
//        int[] userArray = new int[]{1,2,3,4,5};    // array can be assigned like this.

        Scanner userInput = new Scanner(System.in);
        System.out.print("Enter the Element: ");
        int userInt = userInput.nextInt();

        int[] userArray = {1, 5, 10, 15, 20};


        // Insertion at Beginning
        int[] newArray = insertAtBeginning(userArray, userInt);

        for (int i : newArray){
            System.out.print(i + " ");
        }

        System.out.println();


        // Insertion at Mid
        System.out.print("Enter the Location of Input: ");
        int location = userInput.nextInt();

        System.out.print("Enter the Element: ");
        int userValue = userInput.nextInt();

        if (location > 0 && location < userArray.length){
            for (int i : insertAtMid(userArray, userValue, location)){
                System.out.print(i + " ");
            }
        }
        else{
            System.out.println("Location is Out of Range");
        }

        System.out.println();

        // Insertion at End
        System.out.print("Enter the Element: ");
        int userVal = userInput.nextInt();

        for (int i : insertAtEnd(userArray, userVal)){
            System.out.print(i + " ");
        }

        userInput.close();
    }
}
