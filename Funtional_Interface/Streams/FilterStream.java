package Funtional_Interface.Streams;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

public class FilterStream {
    public static void main(String[] args) {
        List<Integer> integerList = Arrays.asList(1,2,3,4,5);

        Stream<Integer> integerStream = integerList.stream();
        Stream<Integer> result = integerStream.filter(item -> item % 2 == 0);
        result.forEach(System.out::println);

        // -------> above code can be enhanced such as

        integerList.stream().filter(item -> item % 2 == 0).forEach(System.out::println);
    }
}
