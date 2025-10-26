// WORKING WITH RECURSIVE FUNCTION TO DISPLAY THE LINKED LIST

package DSA.Linked_List.SInglyLinkedList;

public class LinkedList_3 {
    public static class Node{
        int data;
        Node next;

        public Node(int data){
            this.data = data;
        }
    }

    public static void displayLinkedListRecursivly(Node head){
        if (head == null){
            return;
        }
        System.out.print(head.data + " ");
        displayLinkedListRecursivly(head.next);
//        System.out.println(head.data + " ");  // if line is active, then output is reverse of linkedlist
    }

    public static void main(String[] args) {
        // creating 5 Nodes
        Node n1 = new Node(1);  // head node
        Node n2 = new Node(2);
        Node n3 = new Node(3);
        Node n4 = new Node(4);
        Node n5 = new Node(5);  // tail node

        n1.next = n2;
        n2.next = n3;
        n3.next = n4;
        n4.next = n5;

        // access data of Nodes using Function
        displayLinkedListRecursivly(n1);
    }
}

