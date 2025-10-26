import java.util.Scanner;

public class Recursion_Fibonacci_Series {

    static int fibonacciSeries(int range) {
        if (range == 0 || range == 1) {
            return range;
        }
        return fibonacciSeries(range - 1) + fibonacciSeries(range - 2);
    }

    static void printFibonacciSeries(int fiboNumber) {
        for (int i = 0; i < fiboNumber; i++){
            System.out.print(fibonacciSeries(i) + " ");
        }
    }

    public static void main(String[] args) {
        Scanner userInput = new Scanner(System.in);

        System.out.print("Enter Range of Series: ");
        int userInt = userInput.nextInt();

//        int result = fibonacciSeries(userInt);
//        System.out.println("Fibonacci Series: " + result);

        printFibonacciSeries(userInt);
    }
}
