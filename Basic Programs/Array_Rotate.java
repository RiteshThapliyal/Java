import java.util.Scanner;

public class Array_Rotate {
    public static void main(String[] args) {
        Scanner userInput = new Scanner(System.in);

        System.out.print("Enter the Index: ");
        int userInt = userInput.nextInt();

        int[] intArray = {1, 2, 3, 4, 5};
        int arrayLength = intArray.length;

        int[] newArray = new int[arrayLength];
        int index = 0;
        boolean checkIndex = false;

        if (userInt <= intArray.length){
            for (int i = userInt; i < arrayLength; i++){
                newArray[index] = intArray[i];
                index ++;
            }

            for (int i = 0; i < userInt; i++){
                newArray[index] = intArray[i];
                index ++;
            }
            checkIndex = true;
        }

        // now print the new array which is rotated of original array

        if (!checkIndex){
            System.out.println("Index is out of Range");
        }
        else {
            for (int j : newArray) {
                System.out.print(j + " ");
            }
        }
    }
}
