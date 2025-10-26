package DSA.Trees;

class Node {
    int data;
    Node left;
    Node right;

    Node (int data) {
        this.data = data;
    }
}

public class Implementation {

    static int size = 0;

    public static void displayTree (Node root) {
        if (root == null) return;
        System.out.print(root.data + " --> ");

        if (root.left != null) System.out.print(root.left.data + " ");
        else System.out.print(null + " ");

        if (root.right != null) System.out.print(root.right.data + " ");
        else System.out.print(null + " ");

        System.out.println();

        displayTree(root.left);
        displayTree(root.right);
    }

    public static void displayPreOrder (Node root) {
        if (root == null) return;
        System.out.print(root.data + " ");
        displayPreOrder(root.left);
        displayPreOrder(root.right);
    }

    public static void treeSize (Node root) {
        if (root == null) return;
        size += 1;
        treeSize(root.left);
        treeSize(root.right);
    }

    public static int treeSize2 (Node root) {
        if (root == null) return 0;
        return 1 + treeSize2(root.left) + treeSize2(root.right);
    }

    public static int sumOfTree (Node root) {
        if (root == null) return 0;
        return root.data + sumOfTree(root.left) + sumOfTree(root.right);
    }

    public static int maxElementTree (Node root, int value) {
        if (root == null) return 0;
        int store = value;
        if (store < root.data) store = root.data;
        maxElementTree(root.left, store);
        maxElementTree(root.right, store);

        return store;
    }

    public static void main(String[] args) {
        Node a = new Node(1);
        Node b = new Node(2);
        Node c = new Node(3);

        a.left = b;
        a.right = c;

        Node d = new Node(4);
        Node e = new Node(5);

        b.left = d;
        b.right = e;

        Node f = new Node(6);

        c.right = f;

//        System.out.println(a.left.data);     ------> display data manually

        displayTree(a);

        displayPreOrder(a);

        System.out.println();

        treeSize(a);  // ------> call to calculate the size of the tree

        System.out.println(size);

        System.out.println(treeSize2(a));

        System.out.println(sumOfTree(a));

        System.out.println(maxElementTree(a, a.data));
    }
}
