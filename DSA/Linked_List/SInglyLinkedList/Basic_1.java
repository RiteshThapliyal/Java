package DSA.Linked_List.SInglyLinkedList;

public class Basic_1 {
    public static class Node{
        int data;
        Node next;

        public Node(int data) {
            this.data = data;
        }
    }

    public static void main(String[] args) {
        Node object1 = new Node(1);  // first node
//        System.out.println(object1);  -> this will print the address of the Node
//        object1.data   ---> it is used to access data inside the Node
//        object1.next   ---> it is used to access the address of next Node

        // creating new node
        Node object2 = new Node(2);  // second node

        // now connect two nodes together
        object1.next = object2;  // object1 Node now stores the address of the next Node object2

//        System.out.println(object1.next);   ---> this will print the address of Node 2
//        System.out.println(object2);   ---> this will print the address of Node 2

        // lets create some Nodes

        Node object3 = new Node(3);
        Node object4 = new Node(4);
        Node object5 = new Node(5);


        // connect nodes to each other in a sequence

        object2.next = object3;
        object3.next = object4;
        object4.next = object5;

        // now access Data from Nodes

//        Output: 1
        System.out.println(object1.data);
//        Output: 1 -> 2
        System.out.println(object1.next.data);
//        Output: 1 -> 2 -> 3
        System.out.println(object1.next.next.data);
//        Output: 1 -> 2 -> 3 -> 4
        System.out.println(object1.next.next.next.data);
//        Output: 1 -> 2 -> 3 -> 4 -> 5
        System.out.println(object1.next.next.next.next.data);

        // access data of noded using loop

        Node temp = object1;  // this Node temp is used to point the Node First.

        for (int i = 1; i <= 5; i++){
            System.out.print(temp.data + " ");
            temp = temp.next;
        }

        System.out.println();

        Node store = object1;
        // this loop is valid for "N" size LinkedList
        while (store != null){
            System.out.print(store.data + " ");
            store = store.next;
        }
    }
}
