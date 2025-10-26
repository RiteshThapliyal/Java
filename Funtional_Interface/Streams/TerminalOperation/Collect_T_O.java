package Funtional_Interface.Streams.TerminalOperation;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Collect_T_O {
    public static void main(String[] args) {
        List<Integer> integerList = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);

        List<Integer> evenInteger = integerList.stream()
                .filter(n -> n % 2 == 0)
                .toList();

        System.out.println(evenInteger);

        // ------------> find and match ---------------------

        System.out.println(integerList.stream().findFirst().get());
        System.out.println(integerList.stream().findAny().get());

        List<Integer> integerList1 = Arrays.asList(1, 2, 3, 4, 5);

        // there are three methods named as -> (anyMatch, allMatch, noneMatch)

        boolean matchElement = integerList1.stream()
                .anyMatch(n -> n == 3);

        System.out.println(matchElement);

//        ------------------------------------------------------
    }
}
