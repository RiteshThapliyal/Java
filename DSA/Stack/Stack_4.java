// Push Element at Bottom in the Stack using Recursion

package DSA.Stack;

import java.util.Stack;

public class Stack_4 {
    public static void pushAtBottom(Stack<Integer> map){
        if (map.isEmpty()){
            System.out.print(map.push(6) + " ");
            return;
        }
        int store = map.pop();
        pushAtBottom(map);
        System.out.print(store + " ");
        map.push(store);
    }

    public static void main(String[] args) {
        Stack<Integer> container = new Stack<>();

        container.push(12);
        container.push(18);
        container.push(24);
        container.push(30);
        container.push(36);
        container.push(42);

        pushAtBottom(container);
    }
}
