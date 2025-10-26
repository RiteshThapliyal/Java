import java.util.Scanner;

public class Array_Delete_Element {
    public static void main(String[] args) {
        int[] intArray = {4, 2, 9, 6, 7};
        int userInput = 9;
        int anotherInput = 4;

        for (int i = 0; i < intArray.length; i++){
            if (userInput == intArray[i] || anotherInput == intArray[i]){
                intArray[i] = 0;
            }

        }

        for (int j : intArray) {
            if (j != 0) {
                System.out.print(j + " ");
            }
        }

        // METHOD 2

        Scanner user_Input = new Scanner(System.in);

        int[] userArray = {5, 1, 8, 2, 12, 9};

        System.out.print("Enter the Element: ");
        int userInt = user_Input.nextInt();

        boolean checkOccurrence = false;

        for (int i = 0; i < userArray.length; i++){
            if (userArray[i] == userInt) {
                checkOccurrence = true;

                for (int j = i; j < userArray.length - 1; j++) {
                    userArray[j] = userArray[j + 1];
                }
                break;
            }
        }

        if (!checkOccurrence){
            System.out.println("Element not Found");
        }
        else {
            for (int i = 0; i < userArray.length - 1; i++){
                System.out.print(userArray[i] + " ");
            }
        }
    }
}
