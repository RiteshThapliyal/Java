import java.util.Scanner;

public class Prime_Program {
    public static void main(String[] args) {
        Scanner userInput = new Scanner(System.in);

        System.out.print("Enter any Number: ");
        int userInt = userInput.nextInt();

        if (userInt < 0){
            System.out.println("Negative Numbers are not considered as Prime Numbers");
        }

        if (userInt >= 0 && userInt <= 1){
            System.out.println("Not Prime Number");
        }

        for (int i = 2; i <= userInt; i++){
            if (userInt % i == 0){
                if (userInt == i){
                    System.out.println("Prime Number");
                    break;
                } else {
                    System.out.println("Not Prime Number");
                    break;
                }
            }
        }
    }
}
