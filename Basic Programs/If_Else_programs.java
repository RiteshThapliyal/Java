import java.util.Scanner;

public class If_Else_programs {
    public static void main(String[] args) {
        Scanner user_input = new Scanner(System.in);

        System.out.print("Enter any Number: ");
        int userNum = user_input.nextInt();

        if (userNum < 0){
            System.out.print("Entered Number is Negative");
        } else if (userNum > 0){
            System.out.print("Entered Number is Positive");
        } else{
            System.out.print("Entered Number is Zero");
        }
    }
}
