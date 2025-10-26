package FileHandling;

import java.io.FileWriter;
import java.io.IOException;

public class PracticeWriteAKTU {
    public static void main(String[] args) {
        String fileName = "demo.txt";

        try(FileWriter w = new FileWriter(fileName)){
            w.write("Hello, Ritesh.");
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }
}
