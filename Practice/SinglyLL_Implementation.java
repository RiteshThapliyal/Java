// Index

/*

    Add Element in the Linked List
   ** Display Element of Linked List
    Add Element at Beginning
    Add Element at any Index
   ** Calculate the Length of Linked List
   Get Element from the Linked List
   Delete Element from the Linked List

*/

package Practice;

public class SinglyLL_Implementation {

    public static class Node{
        int data;
        Node next;

        public Node(int data){
            this.data = data;
        }
    }

    public static class LinkedList{
        Node head = null;
        Node tail = null;

        public void add(int data){
            Node temp = new Node(data);
            if (head == null){
                head = temp;
            }
            else{
                tail.next = temp;
            }
            tail = temp;
        }

        public void display(Node head){
//            for (Node temp = head; )
        }
    }

    public static void main(String[] args) {
        LinkedList myList = new LinkedList();

        myList.add(5);
    }
}
