package DSA.Linked_List.SInglyLinkedList;

public class Intersection_LL {
    public static class Node{
        int data;
        Node next;

        Node(int data){
            this.data = data;
        }
    }

    public static void display(Node head){
        Node temp = head;

        while (temp != null){
            System.out.print(temp.data + " ");
            temp = temp.next;
        }
    }

    public static void display2(Node head){
        Node temp = head;

        while (temp != null){
            System.out.print(temp.data + " ");
            temp = temp.next;
        }
    }

    public static int checkIntersection(Node first, Node second, int len1, int len2){
        Node temp = first;
        Node temp2 = second;

        if (len1 > len2){
            int temp0 = len1;
            len1 = len2;
            len2 = temp0;
        }
        else{
            int temp0 = len2;
            len2 = len1;
            len1 = temp0;
        }

        int endPoint = len1 - len2;

        for (int i = 1; i <= endPoint; i++){
            temp = temp.next;
        }

        while (temp != null){
            if (temp == temp2){
                return temp.data;
            }
            temp = temp.next;
            temp2 = temp2.next;
        }
        return -1;
    }
    public static void main(String[] args) {
        Node l1 = new Node(134);
        Node l2 = new Node(223);
        Node l3 = new Node(278);
        Node l4 = new Node(45);
        Node l5 = new Node(23);
        Node l6 = new Node(12);

        l1.next = l2;
        l2.next = l3;
        l3.next = l4;
        l4.next = l5;
        l5.next = l6;

        Node map = new Node(123);
        Node map1 = new Node(456);
        Node map2 = new Node(789);

        map.next = map1;
        map1.next = map2;
        map2.next = l4;

        System.out.println(map.data);

        display(map);
        System.out.println();
        display2(l1);

        int len1 = 6;
        int len2 = 6;

        System.out.println();

        System.out.println(checkIntersection(l1, map, len1, len2));
    }
}
