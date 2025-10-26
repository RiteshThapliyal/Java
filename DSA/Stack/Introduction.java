package DSA.Stack;

import java.util.Stack;

public class Introduction {
    public static void main(String[] args) {
        Stack<Integer> map = new Stack<>();

        map.push(4);
        map.push(12);

        System.out.println(map);

        map.pop();
        System.out.println(map);

        map.peek();
        System.out.println(map.peek());
    }
}
