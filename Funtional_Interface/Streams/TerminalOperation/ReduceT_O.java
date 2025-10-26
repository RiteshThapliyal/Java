package Funtional_Interface.Streams.TerminalOperation;

// sum of elements in list

import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

public class ReduceT_O {
    public static void main(String[] args) {
        List<Integer> integerList = Arrays.asList(1,2,3,4,5,6,7,8,9,10);

        Stream<Integer> integerStream = integerList.stream();
//        int result = integerStream.reduce(0, (acc, num) -> acc + num);
        int result = integerStream.reduce(0, Integer::sum);     // ----> method reference
        System.out.println(result);
    }
}
