package DSA.Linked_List.CircularLinkedList;

public class Singly_CLL {

    public static class Node{
        // singly circular linked list
        int data;
        Node next;

        Node (int data){
            this.data = data;
        }
    }

    public static void display(Node head){
        Node temp = head.next;
        while (temp != head){
            System.out.print(temp.data + " ");
            temp = temp.next;
        }
        System.out.print(temp.data);
    }

    public static void main(String[] args) {
        Node a = new Node(12);
        Node b = new Node(24);
        Node c = new Node(36);
        Node d = new Node(48);
        Node e = new Node(64);
        Node f = new Node(78);

        a.next = b;
        b.next = c;
        c.next = d;
        d.next = e;
        e.next = f;
        f.next = a;

        display(a);
    }
}
