package FileHandling;

import java.io.FileReader;
import java.io.IOException;

public class PracticeReaderAKTU {
    public static void main(String[] args) {
        String fileName = "demo.txt";

        try (FileReader r = new FileReader(fileName)){
            int read = 0;
            while ((read = r.read()) != -1){
                System.out.print((char) read);
            }
        } catch (IOException e) {
            throw new RuntimeException(e.getMessage());
        }
    }
}
