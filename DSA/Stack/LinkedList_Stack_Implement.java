package DSA.Stack;

public class LinkedList_Stack_Implement {
    public static class Node{
        int data;
        Node next;

        Node (int data){
            this.data = data;
        }
    }
    public static class Stack{
        Node head = null;
        int size = 0;

        void push(int data){
            Node temp = new Node(data);
            temp.next = head;
            head = temp;
            size ++;
        }

        int pop(){
            if (head == null){
                System.out.println("Stack is Empty");
                return -1;
            }

            int store = head.data;
            head = head.next;
            size --;
            return store;
        }

        int peek(){
            if (head == null){
                System.out.println("Stack is Empty");
                return -1;
            }

            return head.data;
        }

        int size(){
            return size;
        }

        void display(){
            Node temp = head;

            while (temp != null){
                System.out.print(temp.data + " ");
                temp = temp.next;
            }
            System.out.println();
        }
    }
    public static void main(String[] args) {
        Stack container = new Stack();

        container.push(12);
        container.push(24);
        container.push(36);
        container.push(48);
        container.display();   // 48 -> 36 -> 24 -> 12

        container.pop();  // 48 -> 36 -> 24
        container.display();

        System.out.println(container.size());    // 3

        System.out.println(container.peek());
    }
}
