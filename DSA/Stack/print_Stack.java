package DSA.Stack;

import java.util.Stack;

public class print_Stack {
    public static void main(String[] args) {
        Stack<Integer> container = new Stack<>();
        Stack<Integer> store = new Stack<>();

        container.push(12);
        container.push(24);
        container.push(36);
        container.push(48);
        container.push(60);
        container.push(72);

        System.out.println(container);
        
        while (!container.isEmpty()){
            store.push(container.pop());
        }

        while (!store.isEmpty()){
            System.out.print(container.push(store.pop()) + " ");
        }
    }
}
