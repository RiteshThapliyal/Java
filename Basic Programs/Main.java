public class Main {
    public static void main(String[] args) {
        System.out.print("Hello World");
        System.out.println(); // for new line.

        // type conversion

//        implicit conversion
        /*
        it will done by the compiler itself
        but when the datatype is converting
        from low rank datatype to high rank datatype

        ex: byte -> short -> int -> long -> float -> double

         */

//        explicit conversion
        /*
        it will done by the programmer according to
        the needs and when the high rank datatype
        is converting to low rank datatype.

        ex: double -> float -> long -> int -> short -> byte
         */

//        convert float value in int value

        float myFloat = 5.45f;
        System.out.println(myFloat);

        float myInt = (int)5.45f;
        System.out.println(myInt);

        int my_Int = (int)5.45f;
        System.out.println(my_Int);
    }
}