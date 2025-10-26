/*
LIMITATIONS OF THIS CODE

THERE MUST BE SOME SPACE LEFT IN THE ARRAY TO INSERT ELEMENT.
ARRAY DOES NOT CONTAIN ZERO(0) AT THE BOTTOM OF THE ELEMENTS,
ZERO(0) MUST BE PRESENT IN THE LAST OF THE ARRAY, ANOTHERWISE NO OCCURRENCE OF THE ZERO.
*/


import java.util.Scanner;

public class Array_Element_Insert_2 {
    public static void main(String[] args) {

        int[] nums = new int[6];   // FIXED SIZE
        nums[0] = 1;
        nums[1] = 2;
        nums[2] = 3;
        nums[3] = 4;

        Scanner userInput = new Scanner(System.in);

        System.out.print("Enter the Index: ");
        int userIndex = userInput.nextInt();

        System.out.print("Enter the Element: ");
        int userData = userInput.nextInt();

        int store = 0;

        // BELOW LOOP IS USED TO FOUND THE NUMBER OF ELEMENTS PRESENT IN THE ARRAY
        for (int k = 0; k < nums.length; k++){
            if (nums[k] == 0){
                store = k;
            }
        }

        for (int i = store; i > userIndex; i--){
            nums[i] = nums[i-1];
        }
        nums[userIndex] = userData;

        for (int i : nums){
            if (i != 0){
                System.out.print(i + " ");
            }
        }
    }
}
