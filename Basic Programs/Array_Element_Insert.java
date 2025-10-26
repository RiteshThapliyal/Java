import java.util.Scanner;

public class Array_Element_Insert {
    public static void main(String[] args) {
        Scanner userInput = new Scanner(System.in);

        int[] intArray = {1, 2, 4, 5};
        int arrayLength = intArray.length;
        int[] newArray = new int[arrayLength + 1];

        System.out.print("Enter the Index where you want to Insert Element: ");
        int userIndexInput = userInput.nextInt();

        System.out.print("Enter the Data you want to Insert: ");
        int userDataInput = userInput.nextInt();

        boolean checkArrayRange = false;

        if (userIndexInput < arrayLength){
            for (int i = 0; i < userIndexInput; i++){
                newArray[i] = intArray[i];
            }

            newArray[userIndexInput] = userDataInput;

            for (int i = userIndexInput; i < intArray.length; i++){
                newArray[i + 1] = intArray[i];
            }
            checkArrayRange = true;
        }

        if (!checkArrayRange){
            System.out.println("Input Index is out of Range");
        }
        else {
            for (int i : newArray){
                System.out.print(i + " ");
            }
        }
        userInput.close();
    }
}
