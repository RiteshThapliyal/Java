package DSA.Stack;

import java.util.Scanner;
import java.util.Stack;

public class Stack_3 {
    public static void main(String[] args) {
        Stack<Integer> list = new Stack<>();
        Stack<Integer> map = new Stack<>();
        Scanner userInput = new Scanner(System.in);

//        System.out.print("Enter Index: ");
//        int userIndex  = userInput.nextInt();
//
//        System.out.print("Enter Element: ");
//        int userInt = userInput.nextInt();

        list.push(1);
        list.push(2);
        list.push(3);
        list.push(4);
        list.push(5);
        list.push(6);
        list.push(7);

        while (!list.isEmpty()){
            map.push(list.pop());
        }

        while (!map.isEmpty()){
            list.push(map.pop());
        }
        System.out.println(list);
    }
}
