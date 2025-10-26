import java.util.Scanner;

public class sumOFOddNumbers {

    public static void sumOfOddNumbers(int x){
        int sum = 0;
        for(int i = 1; i <= x; i++){
            if (i % 2 != 0){
                sum = sum + i;
            }
        }
        System.out.println("Sum of Odd Numbers till Entered Number is: " + sum);
    }

    public static void main(String[] args) {
        Scanner userInput = new Scanner(System.in);

        System.out.print("Enter any Number: ");
        int intNum = userInput.nextInt();

        sumOfOddNumbers(intNum);
    }
}
