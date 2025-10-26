// PROGRAM TO FIND THE LENGTH OF LINKED LIST

package DSA.Linked_List.SInglyLinkedList;

public class LinkedList_4 {

    public static class Node{
        int data;
        Node next;

        public Node(int data) {
            this.data = data;
        }
    }

    public static int length(Node knot){
        int count = 0;
        while (knot != null){
            count ++;
            knot = knot.next;
        }
        return count;
    }

    public static void main(String[] args) {
        Node a = new Node(1);
        Node b = new Node(2);
        Node c = new Node(3);
        Node d = new Node(4);

        a.next = b;
        b.next = c;
        c.next = d;

        int length = length(a);

        System.out.print("Length of Linked List is: " + length);
    }
}
