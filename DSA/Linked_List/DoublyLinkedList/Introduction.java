package DSA.Linked_List.DoublyLinkedList;

public class Introduction {
    public static class Node{
        Node prev;
        int data;
        Node next;

        Node (int data){
            this.data = data;
        }
    }

    public static void display(Node head){
        Node temp = head;
        while (temp != null){
            System.out.print(temp.data + " ");
            temp = temp.next;
        }
        System.out.println();
    }

    public static void displayReverse(Node tail){
        Node temp = tail;
        while (temp != null){
            System.out.print(temp.data + " ");
            temp = temp.prev;
        }
        System.out.println();
    }

    public static void displayRandom(Node random){
        while (random.prev != null){
            random = random.prev;
        }
        Node temp = random;
        while (temp != null){
            System.out.print(temp.data + " ");
            temp = temp.next;
        }
    }

    public static void main(String[] args) {
        Node a = new Node(12);
        Node b = new Node(56);
        Node c = new Node(30);
        Node d = new Node(60);
        Node e = new Node(99);

        a.next = b;
        b.prev = a;
        b.next = c;
        c.prev = b;
        c.next = d;
        d.prev = c;
        d.next = e;
        e.prev = d;

        display(a);
        displayReverse(e);
        displayRandom(c);
    }
}
