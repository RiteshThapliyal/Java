package DSA.Linked_List;

class Node {
    int data;
    Node next;

    Node (int data) {
        this.data = data;
    }
}

class LinkedList {
    private Node head = null;
    private Node tail = null;

    public void add (int value) {
        Node temp = new Node(value);

        if (head == null) {
            head = temp;
        }
        else {
            tail.next = temp;
        }
        tail = temp;
    }

    public void addAtBeginning (int value) {
        Node temp = new Node(value);

        if (head == null) {
            head = temp;
            tail = temp;
        }
        else {
            temp.next = head;
            head = temp;
        }
    }

    public void addAtIndex (int index, int value) {
        if (index < 0 || index > size()) {
            System.out.println("Invalid index");
            return;
        }

        if (index == 0) {
            addAtBeginning(value);
        }
        else if (index == size()) {
            add(value);
        }
        else {
            Node temp = new Node(value);
            Node check = head;

            for (int i = 0; i < index - 1; i++){
                check = check.next;
            }
            temp.next = check.next;
            check.next = temp;
        }
    }

    public int size () {
        Node temp = head;
        int count = 0;

        while (temp != null) {
            count += 1;
            temp = temp.next;
        }
        return count;
    }

    public void display () {
        Node temp = head;

        while (temp != null) {
            System.out.print(temp.data + " ");
            temp = temp.next;
        }
        System.out.println();
    }

}

public class NPTEL_Practice_Implementation {
    public static void main(String[] args) {
        LinkedList ll = new LinkedList();

        ll.add(1);
        ll.add(2);
        ll.add(3);

        ll.display();

        ll.addAtBeginning(0);

        ll.display();

    }
}
