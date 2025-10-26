package DSA.Queue;

public class LL_Queue_Implementation {
    public static class Node{
        int data;
        Node next;

        Node (int data){
            this.data = data;
        }
    }

    public static class Queue{
        Node head = null;
        Node tail = null;

        void add(int data){
            Node temp = new Node(data);
            if (head == null){
                head = temp;
            }
            else{
                tail.next = temp;
            }
            tail = temp;
        }

        int remove(){
            if (head == null){
                System.out.println("Queue is Empty");
                return -1;
            }
            else {
                int store = head.data;
                head = head.next;
                return store;
            }
        }

        int peek(){
            if (head == null){
                System.out.println("Queue is Empty");
                return -1;
            }
            return head.data;
        }

        void display(){
            Node temp = head;
            while (temp != null){
                System.out.print(temp.data + " ");
                temp = temp.next;
            }
            System.out.println();
        }

        int size(){
            Node temp = head;
            int length = 0;
            while (temp != null){
                length ++;
                temp = temp.next;
            }

            return length;
        }
    }
    public static void main(String[] args) {
        Queue box = new Queue();

        box.add(23);
        box.display();
        box.add(12);
        box.add(67);
        box.add(34);
        box.add(90);
        box.add(15);
        box.display();
        box.remove();
        box.display();
        System.out.println(box.peek());

        System.out.println(box.size());
    }
}
