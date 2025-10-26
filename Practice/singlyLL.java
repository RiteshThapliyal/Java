package Practice;

//// 1) Creating a Node with its constructor, then make some objects and connect them in a singly linked list
//// print them manually and with using loop.

//public class singlyLL {
//
//    public static class Node{
//        int data;
//        Node next;
//
//        public Node(int data) {
//            this.data = data;
//        }
//    }


//    public static void main(String[] args) {
//        Node n1 = new Node(1);
//        Node n2 = new Node(2);
//        Node n3 = new Node(3);
//        Node n4 = new Node(4);
//        Node n5 = new Node(5);
//
//        n1.next = n2;
//        n2.next = n3;
//        n3.next = n4;
//        n4.next = n5;
//
//        System.out.println(n1.data);
//        System.out.println(n1.next.data);
//        System.out.println(n1.next.next.data);
//        System.out.println(n1.next.next.next.data);
//        System.out.println(n1.next.next.next.next.data);
//
////        now print linked list using loop
//        for (Node temp = n1; temp != null; temp = temp.next){
//            System.out.print(temp.data + " ");
//        }
//
//        System.out.println();
//
//        Node temp = n1;
//
//        while (temp != null){
//            System.out.print(temp.data + " ");
//            temp = temp.next;
//        }
//    }
//}








//// Display Linked List Element
//// Display Linked List Element using Recursion
//// Fetch the Length of Linked List

public class singlyLL {

    public static class Node{
        int data;
        Node next;

        public Node(int data){
            this.data = data;
        }
    }
//    -----------------------------------------------------------

    public static void display(Node head){
        for (Node temp = head; temp != null; temp = temp.next){
            System.out.print(temp.data + " ");
        }
        System.out.println();
    }

//    -----------------------------------------------------------

    //// using recursive approach
    public static void displayRecursively(Node head){
        if (head == null){
            System.out.println();
            return;
        }
        System.out.print(head.data + " ");
        displayRecursively(head.next);
    }

//    -----------------------------------------------------------

    //// Calculate the Size of Linked List

    public static int sizeOfLinkedList(Node head){
        int count = 0;

        for (Node temp = head; temp != null; temp = temp.next){
            count ++;
        }
        return count;
    }

    public static void main(String[] args) {
        Node n1 = new Node(1);
        Node n2 = new Node(2);
        Node n3 = new Node(3);
        Node n4 = new Node(4);
        Node n5 = new Node(5);
        Node n6 = new Node(6);

        n1.next = n2;
        n2.next = n3;
        n3.next = n4;
        n4.next = n5;
        n5.next = n6;

        display(n1);
        displayRecursively(n1);
        System.out.println("Size of Linked List : " + sizeOfLinkedList(n1));
    }
}