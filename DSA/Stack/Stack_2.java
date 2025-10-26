/*
Insert Element at Bottom
*/
package DSA.Stack;

import java.util.Scanner;
import java.util.Stack;

public class Stack_2 {
    public static void main(String[] args) {
        Stack<Integer> list = new Stack<>();
        Stack<Integer> map = new Stack<>();
        Scanner userInput = new Scanner(System.in);

        list.push(1);
        list.push(2);
        list.push(3);
        list.push(4);
        list.push(5);

        while (!list.isEmpty()){
            map.push(list.pop());
        }

        System.out.println(map);

        System.out.print("Enter the Element: ");
        int userInt = userInput.nextInt();
        list.push(userInt);

        while (!map.isEmpty()){
            list.push(map.pop());
        }
        System.out.println(list);
    }
}
