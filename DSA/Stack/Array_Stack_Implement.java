/*
Array on Stack Implementation
Push
Pop
Peek
isEmpty
isFull
Size()
capacity()
*/

package DSA.Stack;

public class Array_Stack_Implement {
    public static class Stack{
        int[] userArray = new int[5];
        int index = 0;

        void push(int data){
            if (isFull()){
                System.out.println("Stack is Full");
                return;
            }
            userArray[index] = data;
            index ++;
        }

        int pop(){
            if (index == 0){
                System.out.println("Stack is Empty");
                return -1;
            }

            int top = userArray[index - 1];
            userArray[index - 1] = 0;
            index --;
            return top;
        }

        int peek(){
            if (index == 0){
                System.out.println("Stack is Empty");
                return -1;
            }

            return userArray[index - 1];
        }

        void display(){
            if (isEmpty()){
                System.out.println("Stack is Empty");
                return;
            }
            for (int i = 0; i <= index - 1; i++){
                System.out.print(userArray[i] + " ");
            }
            System.out.println();
        }

        boolean isEmpty(){
            return index == 0;
        }

        boolean isFull(){
            return index == userArray.length;
        }

        int size(){
            return index;
        }

        int capacity(){
            return userArray.length;
        }
    }
    public static void main(String[] args) {
        Stack container = new Stack();

        container.push(34);
        container.push(12);
        container.push(45);
        container.push(23);
        container.display();

        System.out.println();

        container.pop();
        container.display();

        System.out.println();

        System.out.println(container.peek());
        container.display();

        System.out.println();

        System.out.println(container.size());

        System.out.println(container.isFull());
        System.out.println(container.isEmpty());

        System.out.println(container.capacity());

        System.out.println(container.pop());
    }
}
