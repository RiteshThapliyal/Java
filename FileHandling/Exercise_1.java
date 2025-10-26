package FileHandling;

import java.io.FileReader;
import java.io.IOException;
import java.util.Scanner;

public class Exercise_1 {
    public static void main(String[] args) {
        Scanner userInput = new Scanner(System.in);

        System.out.print("Enter File Name: ");
        String fileName = userInput.nextLine();

        try (FileReader reader = new FileReader(fileName)) {
            int read = 0;
            while ((read = reader.read()) != -1) {
                System.out.print((char) read);
            }
        } catch (IOException exception) {
            System.out.printf("Exception due to: %s", exception.getMessage());
        }
    }
}
