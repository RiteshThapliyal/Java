package DSA.Linked_List.CircularLinkedList;

public class Doubly_CLL {

    public static class Node {
        // DOUBLY LINKED LIST
        Node prev;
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

    public static Node deleteHead(Node head){
        head.next.prev = head.prev;
        head.prev.next = head.next;
        head = head.next;

        return head;
    }

    public static void main(String[] args) {
        Node a = new Node(15);
        Node b = new Node(30);
        Node c = new Node(45);
        Node d = new Node(60);
        Node e = new Node(75);
        Node f = new Node(90);

        a.next = b;
        b.next = c;
        c.next = d;
        d.next = e;
        e.next = f;
        f.next = a;

        a.prev = f;
        b.prev = a;
        c.prev = b;
        d.prev = c;
        e.prev = d;
        f.prev = e;

        display(a);

        System.out.println();

        Node head = deleteHead(a);
        display(head);
    }
}
