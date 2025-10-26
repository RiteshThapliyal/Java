package FileHandling;

import java.io.FileReader;
import java.io.IOException;

public class Read {
    public static void main(String[] args) {
        String fileName = "Example.txt";

        try (FileReader reader = new FileReader(fileName)) {
            int read = 0;
            while ((read = reader.read()) != -1) {
                System.out.print((char) read);
            }
        } catch (IOException exception) {
            System.out.printf("Error is due to: %s", exception.getMessage());
        }
    }
}
