/*
Implementation List

Create a Doubly Linked List.
Display DLL from head, tail, anyPosition.
Insert Element at head, tail, anyPosition.
Deletion at Head, Tail and anyPosition
*/

// SOME SIDE CASES ARE NOT INCLUDED IN INSERTION AND DELETION
// LENGTH CALCULATION IS ALSO NOT INCLUDED.

package DSA.Linked_List.DoublyLinkedList;

public class D_LinkedListClass{

    public static class Node{
        Node prev;
        int data;
        Node next;

        Node (int data){
            this.data = data;
        }
    }

    public static class DLinkedList{
        Node head = null;
        Node tail = null;

        public void add(int data) {
            Node temp = new Node(data);

            if (head == null){
                head = temp;
            }
            else{
                temp.prev = tail;
                tail.next = temp;
            }
            tail = temp;
        }

        public void displayFromHead(){
            Node temp = head;
            while (temp != null){
                System.out.print(temp.data + " ");
                temp = temp.next;
            }
            System.out.println();
        }

        public void displayFromTail(){
            Node temp = tail;
            while (temp != null){
                System.out.print(temp.data + " ");
                temp = temp.prev;
            }
            System.out.println();
        }

        public void displayFromRandomIndex(Node Index){
            Node temp = Index;

            while (temp.prev != null){
                temp = temp.prev;
            }

            while (temp != null){
                System.out.print(temp.data + " ");
                temp = temp.next;
            }
        }

        public void addAtHead(int data){
            Node temp = new Node(data);

            temp.next = head;
            head.prev = temp;
            head = temp;
        }

        // side cases are not included
        public void addAt(int index, int data){
            Node temp = new Node(data);
            Node ptr = head;

            for (int i = 0; i < index - 1; i++){
                ptr = ptr.next;
            }
            temp.next = ptr.next;
            temp.prev = temp;
            ptr.next.prev = temp;
            ptr.next = temp;
        }

        public void deleteHead(){
            head = head.next;
            head.prev = null;
        }

        public void deleteTail(){
            tail = tail.prev;
            tail.next = null;
        }

        // side cases are not included.
        public void deleteAt(int index){
            Node temp = head;
            for (int i = 0; i < index - 1; i++){
                temp = temp.next;
            }
            temp.next = temp.next.next;
            temp.next.next.prev = temp;
        }
    }

    public static void main(String[] args) {
        DLinkedList list = new DLinkedList();

        // THIS FUNCTION ADD'S THE VALUE AT THE END.
        list.add(23);
        list.add(12);
        list.add(67);
        list.add(45);
        list.add(89);
        list.add(10);

        // DISPLAY FROM HEAD
        list.displayFromHead();

        // DISPLAY FROM TAIL
        list.displayFromTail();

        // DISPLAY IF ANY RANDOM INDEX IS GIVEN
        list.displayFromRandomIndex(list.head.next.next.next);

        System.out.println();

        // INSERTION AT START OF LINKEDLIST
        list.addAtHead(60);
        list.displayFromHead();

        list.add(49);   // ADD ELEMENT AT TAIL
        list.displayFromHead();

        // INSERT ELEMENT AT GIVEN INDEX
        list.addAt(4, 40);
        list.displayFromHead();

        // DELETION AT HEAD, TAIL, ANYPOSITION.
        list.deleteHead();
        list.displayFromHead();

        list.deleteTail();
        list.displayFromHead();

        list.deleteAt(4);
        list.displayFromHead();
    }
}