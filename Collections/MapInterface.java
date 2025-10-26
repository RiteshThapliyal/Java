package Collections;

import java.util.HashMap;
import java.util.Map;

public class MapInterface {
    public static void main(String[] args) {
        Map<Integer, String> student = new HashMap<>();

        student.put(1, "Ritesh");
        student.put(2, "Ronit");
        student.put(3, "Niraj");
        student.put(4, "Priyanshu");
        student.put(5, "Ashish");

        System.out.println(student.get(1));

        // print all the hashmap keys and it's corresponding values
        for (Map.Entry<Integer, String> map : student.entrySet()){
            System.out.print(map + " ");
        }
    }
}
