package DSA.Array_and_Hashing.Array;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

public class ArrayInsertionOptimized {

    public static List<Integer> insertAtBeginning(List<Integer> nums, int element) {
        nums.add(0, element); // Insert at the beginning
        return nums;
    }

    public static List<Integer> insertAtMid(List<Integer> nums, int element, int location) {
        if (location < 0 || location > nums.size()) {
            throw new IllegalArgumentException("Invalid location: " + location);
        }
        nums.add(location, element); // Insert at the given index
        return nums;
    }

    public static List<Integer> insertAtEnd(List<Integer> nums, int element) {
        nums.add(element); // Append at the end
        return nums;
    }

    public static void main(String[] args) {
        Scanner userInput = new Scanner(System.in);

        // Sample array
        List<Integer> userArray = new ArrayList<>(Arrays.asList(1, 5, 10, 15, 20));

        // Insertion at Beginning
        System.out.print("Enter the Element to Insert at Beginning: ");
        int userInt = userInput.nextInt();
        System.out.println("New Array: " + insertAtBeginning(userArray, userInt));

        // Insertion at Mid
        System.out.print("Enter the Location for Mid Insertion: ");
        int location = userInput.nextInt();
        System.out.print("Enter the Element for Mid Insertion: ");
        int userValue = userInput.nextInt();

        try {
            System.out.println("New Array: " + insertAtMid(userArray, userValue, location));
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }

        // Insertion at End
        System.out.print("Enter the Element to Insert at End: ");
        int userVal = userInput.nextInt();
        System.out.println("New Array: " + insertAtEnd(userArray, userVal));

        userInput.close(); // Close Scanner to prevent resource leaks
    }
}