import java.util.Scanner;

public class Password_Checker {
    public static void main(String[] args) {

        // password checker until a valid password
        Scanner userInput = new Scanner(System.in);

        int originalPassword = 1234;

        while (true){
            System.out.print("Enter four digit Password: ");
            int userPassword = userInput.nextInt();

            if (originalPassword == userPassword){
                System.out.println("Password Matched");
                break;
            } else {
                System.out.println("Incorrect Password");
            }
        }
    }
}

// same code is done by do while loop

//import java.util.Scanner;
//
//public class Test{
//    public static void main(String[] args) {
//        Scanner userInput = new Scanner(System.in);
//
//        int originalPassword = 1234;
//
//        do {
//            System.out.println("Enter four digit Password: ");
//            int userPassword = userInput.nextInt();
//            if (userPassword == originalPassword){
//                System.out.println("Password Matched");
//                break;
//            } else {
//                System.out.println("Password not Matched");
//            }
//        } while (true);
//    }
//}