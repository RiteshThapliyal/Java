import java.util.Scanner;

public class Array_Count_Occurrence {
    public static void main(String[] args) {
        Scanner userInput = new Scanner(System.in);

        System.out.print("Enter an Element: ");
        int userInt = userInput.nextInt();

        int[] userArray = {5, 1, 4, 8, 9, 2, 1, 5, 2};
        boolean occurrenceCheck = false;
        int countOccurrence = 0;

        for (int i = 0; i < userArray.length; i++){
            if (userArray[i] == userInt){
                countOccurrence += 1;
                occurrenceCheck = true;
            }
        }

        if (!occurrenceCheck){
            System.out.println("Element not Found");
        }
        else {
            System.out.println("Number of Occurrence of Entered Element: " + countOccurrence);
        }
    }
}
