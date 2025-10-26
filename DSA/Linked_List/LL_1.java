// Find and delete node from the end of the linked list

package DSA.Linked_List;

import java.util.Scanner;

public class LL_1 {
    public static class Node{
        int data;
        Node next;

        Node (int data){
            this.data = data;
        }
    }

    public static Node fetchElement(Node n1, int target){
        Node dummy = n1;
        Node right = n1;
        Node left = n1;

        for (int i = 0; i <= target; i++){
            right = right.next;
        }

        while (right != null){
            right = right.next;
            left = left.next;
        }
        left.next = left.next.next;

        return dummy.next;
    }
    public static void main(String[] args) {
        Scanner userInput = new Scanner(System.in);

        Node n1 = new Node(23);
        Node n2 = new Node(12);
        Node n3 = new Node(56);
        Node n4 = new Node(78);
        Node n5 = new Node(34);
        Node n6 = new Node(90);
        Node n7 = new Node(88);

        n1.next = n2;
        n2.next = n3;
        n3.next = n4;
        n4.next = n5;
        n5.next = n6;
        n6.next = n7;

        System.out.print("Enter the Index you want to access from last: ");
        int userInt = userInput.nextInt();

        fetchElement(n1, userInt);
    }
}
