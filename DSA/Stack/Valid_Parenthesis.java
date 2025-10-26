package DSA.Stack;

import java.util.Scanner;
import java.util.Stack;

public class Valid_Parenthesis {

    public static boolean isOpening (char bracket) {
        return bracket == '[' || bracket == '{' || bracket == '(';
    }

    public static boolean isClosing (char bracket) {
        return bracket == ']' || bracket == '}' || bracket == ')';
    }

    public static boolean isMatching(char open, char close) {
        return (open == '(' && close == ')') ||
                (open == '{' && close == '}') ||
                (open == '[' && close == ']');
    }

    public static boolean checkBracket (String str) {
        if (str.isEmpty() || str.length() % 2 != 0) return false;

        Stack<Character> container = new Stack<>();
        for (int i = 0; i < str.length(); i++) {
            if (isOpening(str.charAt(i))) {
                container.push(str.charAt(i));
            }
            else if (isClosing(str.charAt(i))) {
                if (container.isEmpty() || !isMatching(container.peek(), str.charAt(i))) {
                    return false;
                }
                container.pop();
            }
            else {
                return false;
            }
        }

        return container.isEmpty();
    }

    public static void main(String[] args) {
        Scanner userInput = new Scanner(System.in);

        System.out.print("Enter Parenthesis: ");
        String userString = userInput.next();

        boolean result = checkBracket(userString);

        if (result) {
            System.out.println("Valid");
        }
        else {
            System.out.println("Not Valid");
        }
    }
}
