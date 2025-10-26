package Funtional_Interface;

import java.util.function.BiFunction;

public class biFuntional {
//    public static BiFunction<Integer, Integer, Integer> addFunction =
//            (a, b) -> a + b;

    // enhance the code by method references
    public static BiFunction<Integer, Integer, Integer> addFunction =
            Integer::sum;

    public static BiFunction<Integer, Integer, Integer> subFunction =
            Integer::min;

    public static void main(String[] args) {
        System.out.println(addFunction.apply(10, 20));
        System.out.println(subFunction.apply(30, 10));
    }
}
