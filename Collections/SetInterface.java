package Collections;

import java.util.HashSet;
import java.util.Set;

public class SetInterface {
    public static void main(String[] args) {
        Set<String> value = new HashSet<>();
        value.add("Ritesh");
        value.add("Ronit");
        value.add("Niraj");
        value.add("Priyanshu");
        value.add("Ashish");

        for (String str : value) {
            System.out.print(str + " ");
        }

    }
}
