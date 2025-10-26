package ExceptionHandling.CustomException;

import java.util.Scanner;

class Adult extends Exception {
    Adult (String query) {
        super(query);
    }
}

public class main {

    // " below code is not ready to handle exception therefore mention the 'throws keyword'
    // so that called method handle exception with its own. '

//    "In Other words" --> Throws keyword is used to say that who call me also handle its own exception
    // my work is to just compile the written lines.

//    public static void checkAge (int age) throws Adult {
//        if (age < 18) {
//            throw new Adult("Smaller than Adult");
//        }
//        else {
//            System.out.println("Adult");
//        }
//    }

    // if throws is not written in the method signature then programmer should handle
    // exception in it's called method (just as main method in this example)

    public static void checkAge(int age) {
        try {
            if (age < 18) {
                throw new Adult("Age is Smaller than a Adult");
            }
            else {
                System.out.println("Adult");
            }
        } catch (Adult e) {
            System.out.println(e.getMessage());
        }
    }

    public static void main(String[] args) {
        Scanner userInput = new Scanner(System.in);

        System.out.print("Enter the Age: ");
        int userInt = userInput.nextInt();
        checkAge(userInt);


    }
}
