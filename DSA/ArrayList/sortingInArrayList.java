package DSA.ArrayList;
import java.util.ArrayList;
import java.util.Collections;

public class sortingInArrayList {
    public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList<>();

        list.add(5);
        list.add(1);
        list.add(18);
        list.add(10);
        list.add(4);

        System.out.println("Unsorted ArrayList");
        System.out.println(list);

        // sort the ArrayList
        System.out.println("Sorted ArrayList");
        Collections.sort(list);
        System.out.println(list);

        // descending order sorted ArrayList
        System.out.println("Descending Order Sorted ArrayList");
        Collections.reverse(list);
        System.out.println(list);
    }
}
