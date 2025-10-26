package Funtional_Interface;

@FunctionalInterface
interface Addition {
    int add(int a, int b);
}

public class Parameter_Func {
    public static void main(String[] args) {
        Addition addition = (a , b) -> {
            return a + b;
        };

        System.out.println(addition.add(3,4));
    }
}
