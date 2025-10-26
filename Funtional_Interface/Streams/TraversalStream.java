package Funtional_Interface.Streams;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

public class TraversalStream {
    public static void main(String[] args) {
        List<String> list = Arrays.asList("Ritesh", "Ronit", "Niraj", "Priyanshu", "Ashish");

        Stream<String> stream = list.stream();
        stream.forEach(System.out::println);   // -------> by method reference


        Stream<String> stream1 = list.stream();
        stream1.forEach((item) -> System.out.println(item));    // ------> by lambda expression
    }
}
