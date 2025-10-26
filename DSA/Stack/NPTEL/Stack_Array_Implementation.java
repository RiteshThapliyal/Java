/*
Push
pop
peek
isEmpty
isFull
Size
*/

package DSA.Stack.NPTEL;

class Stack {
    private int[] stackArray = new int[5];
    private int top = 0;

    public void push (int data) {
        if (top == stackArray.length) {
            System.out.println("Stack Overflow");
            return;
        }
        stackArray[top] = data;
        top += 1;
    }

    public int pop () {
        if (top == 0) {
            System.out.println("Stack Underflow");
            return -1;
        }
        top -= 1;
        return stackArray[top];
    }

    public int peek () {
        if (top == 0) {
            System.out.println("Stack Underflow");
            return -1;
        }
        return stackArray[top - 1];
    }
}

public class Stack_Array_Implementation {
    public static void main(String[] args) {
        Stack myStack = new Stack();

        myStack.push(1);
        myStack.push(2);
        myStack.push(3);
        myStack.push(4);

        System.out.println("Peek Element: " + myStack.peek());
        System.out.println("Pop Element: " + myStack.pop());
        System.out.println("Pop Element: " + myStack.pop());
        System.out.println("Peek Element: " + myStack.peek());
    }
}
