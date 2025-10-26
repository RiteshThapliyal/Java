package DSA.Trees;

// Current file taking Node from its Previous class where i have created a Node class.

public class Implement_Practice {

    static int count = 0;

    public static void display (Node root) {
        if (root == null) return;
        System.out.print(root.data + " -> ");
        if (root.left != null) System.out.print(root.left.data + " ");
        if (root.right != null) System.out.print(root.right.data + " ");

        System.out.println();

        display(root.left);
        display(root.right);
    }

    public static void displayPreOrder (Node root) {
        if (root == null) return;
        System.out.print(root.data + " ");

        displayPreOrder(root.left);
        displayPreOrder(root.right);
    }

    public static void displayInOrder (Node root) {
        if (root == null) return;

        displayInOrder(root.left);
        System.out.print(root.data + " ");
        displayInOrder(root.right);

        // System.out.println();
    }

    public static void displayPostOrder (Node root) {
        if (root == null) return;

        displayPostOrder(root.left);
        displayPostOrder(root.right);
        System.out.print(root.data + " ");
    }

    public static void sizeOfTree (Node root) {
        if (root == null) return;
        count ++;
        if (root.left != null) sizeOfTree(root.left);
        if (root.right != null) sizeOfTree(root.right);
    }

    public static int sizeOfTree2(Node root) {
        if (root == null) return 0;
        return 1 + sizeOfTree2(root.left) + sizeOfTree2(root.right);
    }

    public static int sumOfTree(Node root) {
        if (root == null) return 0;
        return root.data + sumOfTree(root.left) + sumOfTree(root.right);
    }

    public static int maxOfTree(Node root) {
        if (root == null) return 0;

        int left = maxOfTree(root.left);
        int right = maxOfTree(root.right);

        return Math.max(root.data, Math.max(left, right));
    }

    public static int heightOfTree(Node root) {
        if (root == null) return 0;
        return 1 + Math.max(heightOfTree(root.left), heightOfTree(root.right));
    }

    // product of the Tree
    public static int productOfTree(Node root) {
        if (root == null) return 1;
        return root.data * productOfTree(root.left) * productOfTree(root.right);
    }

    // minimum value in the Tree
    public static int minOfTree(Node root) {
        if (root == null) return Integer.MAX_VALUE;
        return Math.min(root.data, Math.min(minOfTree(root.left), minOfTree(root.right)));
    }

    // nth level Traversal
    public static void nLevelTraversal(Node root, int level) {
        if (root == null) return;
        if (level == 1) System.out.print(root.data + " ");
        nLevelTraversal(root.left, level-1);
        nLevelTraversal(root.right, level-1);
    }

    public static void main(String[] args) {
        Node one = new Node(1);
        Node two = new Node(2);
        Node three = new Node(3);

        one.left = two;
        one.right = three;

        Node four = new Node(4);
        Node five = new Node(5);

        two.left = four;
        two.right = five;

        Node six = new Node(6);
        three.right = six;

        display(one);

        displayPreOrder(one);
        System.out.println();
        displayInOrder(one);
        System.out.println();
        displayPostOrder(one);
        System.out.println();

        // calculate the size of the tree
        sizeOfTree(one);
        System.out.println(count);
        System.out.println(sizeOfTree2(one));
        System.out.println(sumOfTree(one));
        System.out.println(maxOfTree(one));
        System.out.println(heightOfTree(one));
        System.out.println(productOfTree(one));
        System.out.println(minOfTree(one));
        nLevelTraversal(one, 3);
    }
}
