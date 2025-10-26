// Insert Element in the Array at any Position

package Practice;
import java.util.Scanner;

public class LeetCode_2 {
    public static void main(String[] args) {
        int[] userArray = {1, 2, 3, 5, 6, 7, 8, 9, 10};
        int[] anotherArray = new int[userArray.length + 1];

        Scanner userInput = new Scanner(System.in);

        System.out.print("Enter the Element: ");
        int userInt = userInput.nextInt();

        System.out.print("Enter the Index: ");
        int userIndex = userInput.nextInt();

        if (userIndex >=0 && userIndex <= userArray.length){
            for (int i = 0; i < userIndex; i++) {
                anotherArray[i] = userArray[i];
            }

            anotherArray[userIndex] = userInt;

            for (int i = userIndex; i < userArray.length; i++) {
                anotherArray[i + 1] = userArray[i];
            }

            for (int i : anotherArray) {
                System.out.print(i + " ");
            }
        }
        else {
            System.out.println("Index out of Array Length");
        }

        userArray = null;   // and i can also do like this, userArray = new int[0]

        userInput.close();
    }
}