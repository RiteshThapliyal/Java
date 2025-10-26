// WORKING WITH FUNCTION TO DISPLAY THE LINKED LIST

package DSA.Linked_List.SInglyLinkedList;

public class LinkedList_2 {
    public static class Node{
        int data;
        Node next;

        public Node(int data){
            this.data = data;
        }
    }

    public static void displayLinkedList(Node head){
        Node temp = head;

        while (temp != null){
            System.out.print(temp.data + " ");
            temp = temp.next;
        }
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
        displayLinkedList(n1);
    }
}
