package Funtional_Interface.Streams;

/*
Stream Pipeline

1) Source
2) Intermediate Operations (Filtering)
3) Terminal Operations (Collecting)
*/

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class StreamPipeline1 {
    public static void main(String[] args) {
        List<Integer> integerList = Arrays.asList(1,2,3,4,5,6,7,8,9,10);
        List<Integer> evenIntegerList = new ArrayList<>();

        for (int i : integerList) {
            if (i % 2 == 0) {
                evenIntegerList.add(i);
            }
        }

        System.out.println("Even Integer List: " + evenIntegerList);


        // --------------------> same task using Stream Pipeline

        List<Integer> integerList1 = Arrays.asList(1,2,3,4,5,6,7,8,9,10);
        List<Integer> evenIntegerList1 = integerList1.stream()
                .filter(num -> num % 2 == 0)
                .toList();

        System.out.println("With using Stream: " + evenIntegerList1);
    }
}
