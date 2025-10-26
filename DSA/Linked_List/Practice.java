package DSA.Linked_List;

public class Practice {
    public static class Node{
        int data;
        Node next;

        Node (int data){
            this.data = data;
        }
    }

    public static class SinglyLinkedList{
        Node head = null;
        Node tail = null;

        void add(int data){
            Node temp = new Node(data);
            if (head == null){
                head = temp;
            }
            else{
                tail.next = temp;
            }
            tail = temp;
        }

        void display(){
            Node temp = head;

            while (temp != null){
                System.out.print(temp.data + " ");
                temp = temp.next;
            }
            System.out.println();
        }

        int length(){      // implement length with for loop
            // Node temp = head;
            int count = 0;

            for (Node temp = head; temp != null; temp = temp.next){
                count ++;
            }
            return count;
        }

        void addAtBeginning(int data){
            Node temp = new Node(data);

            if (head == null){
                add(temp.data);
            }
            else{
                temp.next = head;
                head = temp;
            }
        }

        void addAtIndex(int index, int data){

        }
    }
    public static void main(String[] args){
        SinglyLinkedList list = new SinglyLinkedList();

        list.add(56);
        list.add(34);
        list.add(12);
        list.add(89);

        list.display();

        System.out.println("Length of LinkedList " + list.length());

        list.addAtBeginning(100);

        list.display();

        list.addAtIndex(2, 200);
    }
}
