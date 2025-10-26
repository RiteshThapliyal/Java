// main method overloading with different parameters

package Strings;

public class Practice {
    public static void main(String[] args) {
        System.out.println("Ritesh Thapliyal");

        main(args, 20);
        main(args, 90.5f);
        main(50f);
    }

    public static void main(String[] args, int age) {
        System.out.println(age);
    }

    public static void main(String[] args, float percentage) {
        System.out.println(percentage);
    }

    public static void main(double gross) {
        System.out.println(gross);
    }
}
