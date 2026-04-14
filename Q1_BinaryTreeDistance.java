// Program to print nodes at distance K from root

class Node {
    int data;
    Node left;
    Node right;

    Node(int data) {
        this.data = data;
        this.left = null;
        this.right = null;
    }
}

public class Q1_BinaryTreeDistance {

    // Recursive function
    public static void printNodesAtDistanceK(Node root, int k, int level) {

        // If tree is empty
        if (root == null) return;

        // If we reached required level
        if (level == k) {
            System.out.print(root.data + " ");
            return;
        }

        // Go left and right
        printNodesAtDistanceK(root.left, k, level + 1);
        printNodesAtDistanceK(root.right, k, level + 1);
    }

    public static void main(String[] args) {

        // Creating sample tree
        Node root = new Node(1);
        root.left = new Node(2);
        root.right = new Node(3);
        root.left.left = new Node(4);
        root.left.right = new Node(5);
        root.right.left = new Node(6);
        root.right.right = new Node(7);

        int k = 2;

        System.out.print("Nodes at distance " + k + ": ");
        printNodesAtDistanceK(root, k, 0);
    }
}