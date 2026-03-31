// AVL Tree - Self-Balancing Binary Search Tree
// Maintains balance factor (height difference) of at most 1 for every node
public class AVLTree {

    private static class Node {
        int data;
        int height;
        Node left;
        Node right;

        Node(int data) {
            this.data = data;
            this.height = 1;
            this.left = null;
            this.right = null;
        }
    }

    private Node root;

    private int height(Node node) {
        return (node == null) ? 0 : node.height;
    }

    private int balanceFactor(Node node) {
        return (node == null) ? 0 : height(node.left) - height(node.right);
    }

    private void updateHeight(Node node) {
        node.height = 1 + Math.max(height(node.left), height(node.right));
    }

    // Right rotation (LL case)
    private Node rotateRight(Node y) {
        Node x  = y.left;
        Node T2 = x.right;

        x.right = y;
        y.left  = T2;

        updateHeight(y);
        updateHeight(x);

        return x;
    }

    // Left rotation (RR case)
    private Node rotateLeft(Node x) {
        Node y  = x.right;
        Node T2 = y.left;

        y.left  = x;
        x.right = T2;

        updateHeight(x);
        updateHeight(y);

        return y;
    }

    // Insert - O(log n)
    public void insert(int data) {
        root = insertRec(root, data);
    }

    private Node insertRec(Node node, int data) {
        // standard BST insert
        if (node == null) return new Node(data);
        if (data < node.data)      node.left  = insertRec(node.left, data);
        else if (data > node.data) node.right = insertRec(node.right, data);
        else return node; // duplicates not allowed

        updateHeight(node);

        int balance = balanceFactor(node);

        // LL case
        if (balance > 1 && data < node.left.data)
            return rotateRight(node);

        // RR case
        if (balance < -1 && data > node.right.data)
            return rotateLeft(node);

        // LR case
        if (balance > 1 && data > node.left.data) {
            node.left = rotateLeft(node.left);
            return rotateRight(node);
        }

        // RL case
        if (balance < -1 && data < node.right.data) {
            node.right = rotateRight(node.right);
            return rotateLeft(node);
        }

        return node;
    }

    // Delete - O(log n)
    public void delete(int data) {
        root = deleteRec(root, data);
    }

    private Node deleteRec(Node node, int data) {
        if (node == null) return null;

        if (data < node.data) {
            node.left = deleteRec(node.left, data);
        } else if (data > node.data) {
            node.right = deleteRec(node.right, data);
        } else {
            if (node.left == null || node.right == null) {
                node = (node.left != null) ? node.left : node.right;
            } else {
                // in-order successor
                Node successor = node.right;
                while (successor.left != null) successor = successor.left;
                node.data  = successor.data;
                node.right = deleteRec(node.right, successor.data);
            }
        }

        if (node == null) return null;

        updateHeight(node);

        int balance = balanceFactor(node);

        // LL case
        if (balance > 1 && balanceFactor(node.left) >= 0)
            return rotateRight(node);

        // LR case
        if (balance > 1 && balanceFactor(node.left) < 0) {
            node.left = rotateLeft(node.left);
            return rotateRight(node);
        }

        // RR case
        if (balance < -1 && balanceFactor(node.right) <= 0)
            return rotateLeft(node);

        // RL case
        if (balance < -1 && balanceFactor(node.right) > 0) {
            node.right = rotateRight(node.right);
            return rotateLeft(node);
        }

        return node;
    }

    public boolean contains(int data) {
        Node current = root;
        while (current != null) {
            if (data == current.data) return true;
            current = (data < current.data) ? current.left : current.right;
        }
        return false;
    }

    public int height() { return height(root); }

    public void inOrder() {
        System.out.print("In-order: ");
        inOrderRec(root);
        System.out.println();
    }

    private void inOrderRec(Node node) {
        if (node == null) return;
        inOrderRec(node.left);
        System.out.print(node.data + "(bf=" + balanceFactor(node) + ") ");
        inOrderRec(node.right);
    }

    public static void main(String[] args) {
        AVLTree avl = new AVLTree();

        // inserting in sorted order would degenerate a plain BST; AVL keeps it balanced
        int[] values = {10, 20, 30, 40, 50, 25};
        for (int v : values) {
            avl.insert(v);
            System.out.println("Inserted " + v + " | Tree height: " + avl.height());
        }

        System.out.println();
        avl.inOrder();

        System.out.println("\nContains 25: " + avl.contains(25)); // true
        System.out.println("Contains 99: " + avl.contains(99)); // false

        System.out.println("\nAfter deleting 30:");
        avl.delete(30);
        avl.inOrder();
        System.out.println("Tree height: " + avl.height());
    }
}
