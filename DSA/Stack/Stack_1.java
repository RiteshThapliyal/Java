/*
Create a Stack of User Input Values.  (15-25)
Reverse the Stack.  (29-35)
Copy the Stack in same Order.  (39-42)
*/

package DSA.Stack;

import java.util.Scanner;
import java.util.Stack;

public class Stack_1 {
    public static void main(String[] args) {
        Scanner userInput = new Scanner(System.in);
        Stack<Integer> key = new Stack<>();
        Stack<Integer> map = new Stack<>();
        Stack<Integer> copy = new Stack<>();

        System.out.print("Enter the size of the Stack: ");
        int size = userInput.nextInt();

        for (int i = 1; i <= size; i++)
        {
            System.out.printf("Enter the Element at %d: ", i);
            int value = userInput.nextInt();
            key.push(value);
        }

        System.out.println(key);

        while (!key.isEmpty()){
            map.push(key.peek());
            key.pop();
        }

        System.out.println(key);
        System.out.println(map);

        while (!map.isEmpty()){
            copy.push(map.pop());
        }
        System.out.println(copy);
    }
}
