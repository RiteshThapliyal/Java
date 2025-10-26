package FileHandling;

import java.io.FileWriter;
import java.io.IOException;

public class Write {
    public static void main(String[] args) {
        String fileName = "Example.txt";

        try (FileWriter writer = new FileWriter(fileName)) {
            writer.write("Hello and Welcome you all in the prime era of Coding.");
            writer.flush();
            System.out.println("Data is Successfully Written in the File.");
        } catch (IOException exception) {
            System.out.printf("Exception due to: %s", exception.getMessage());
        }
    }
}
