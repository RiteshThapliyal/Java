/*
OWN LINKED LIST CLASS

ADD ELEMENTS TO LINKED LIST
DISPLAY ELEMENTS OF LINKED LIST
LENGTH OF LINKED LIST
INSERT ELEMENT AT START, ANY INDEX, AND LAST
ACCESS ELEMENT AT ANY INDEX
DELETE ELEMENT OF LINKED LIST
*/


// Alternative Method of Calculating Size of Linked List

package DSA.Linked_List.SInglyLinkedList;

public class Implementation_LinkedList {

    public static class Node{
        int data;
        Node next;

        public Node(int data) {
            this.data = data;
        }
    }

    public static class LinkedList{
        Node head = null;
        Node tail = null;

        public void add(int data){  // add function to create a new node on LinkedList
            Node temp = new Node(data);
            if (head == null){
                head = temp;
            }
            else{
                tail.next = temp;
            }
            tail = temp;
        }

        public void display(){  // display function to display the elements of LinkedList
            Node temp = head;
            while (temp != null){
                System.out.print(temp.data + " ");
                temp = temp.next;
            }
            System.out.println();   // this line is only for adding new line to the output terminal
        }

        // PROBLEM WITH THIS FUNCTION IS, ITS TIME COMPLEXITY O(N)
        // TO RESOLVE THE TIME COMPLEXITY WE CAN MAKE A NEW VARIABLE IN LINKED LIST CLASS
        // OF NAME LENGTH TO TRACK THE LENGTH FOR EVERY INSERTION.

        public int length(){  // length function to calculate the length of LinkedList
            int count = 0;
            Node temp = head;
            while (temp != null){
                count ++;
                temp = temp.next;
            }
            return count;
        }

        public void addAtBeginning(int data){
            Node temp = new Node(data);

            if (head == null){
                head = temp;
                tail = temp;
            }
            else{
                temp.next = head;
                head = temp;
            }
        }

        public void addAtIndex(int index, int data){
            Node temp = new Node(data);
            Node point = head;

            if (index == 0){
                addAtBeginning(data);
                return;
            }
            else if (index == length()){
                add(data);
                return;
            }
            else if (index < 0 || index > length()){
                System.out.print("Index is Out of Range");
                return;
            }

            for (int i = 0; i < index - 1; i++){
                point = point.next;
            }
            temp.next = point.next;
            point.next = temp;
        }

        public void getAt(int index){
            Node temp = head;
            if (index < 0 || index > length()){
                System.out.println("Index is out of Range");
                return;
            }
            for (int i = 0; i < index; i++){
                temp = temp.next;
            }
            System.out.println(temp.data);
        }

        public void deleteAt(int index){
            if (index == 0){
                head = head.next;
                return;
            }
            else if(index < 0 || index > length()){
                System.out.println("Index is out of Range");
                return;
            }

            Node temp = head;
            for (int i = 0; i < index - 1; i++){
                temp = temp.next;
            }
            temp.next = temp.next.next;
            tail = temp;
        }
    }

    public static void main(String[] args) {
//        Node n = new Node(34);
//        System.out.println(n.data);
//        System.out.println(n.next);
//        System.out.println(n);
        LinkedList list = new LinkedList();
        LinkedList map = new LinkedList();

        list.add(45);
        list.add(59);
        list.add(12);

        list.display();

        System.out.println(); // for new line between output

        int length = list.length();
        System.out.print(length + " ");

        list.addAtBeginning(99);

        System.out.println();  // for new line only

        list.display();

        // insert data at any given index
        list.addAtIndex(2, 100);

        list.display();

        list.getAt(2);  // access element at any index of Linked List

        list.deleteAt( 0);
//        System.out.println(list.head.data);
        list.display();
    }
}
