// Binary Search Tree (BST)
public class BinarySearchTree {

    private static class Node {
        int data;
        Node left;
        Node right;

        Node(int data) {
            this.data = data;
            this.left = null;
            this.right = null;
        }
    }

    private Node root;

    public BinarySearchTree() {
        root = null;
    }

    // Insert - O(h) where h is tree height
    public void insert(int data) {
        root = insertRec(root, data);
    }

    private Node insertRec(Node node, int data) {
        if (node == null) return new Node(data);
        if (data < node.data)      node.left  = insertRec(node.left, data);
        else if (data > node.data) node.right = insertRec(node.right, data);
        // duplicate values are ignored
        return node;
    }

    // Search - O(h)
    public boolean contains(int data) {
        return searchRec(root, data);
    }

    private boolean searchRec(Node node, int data) {
        if (node == null) return false;
        if (data == node.data) return true;
        if (data < node.data)  return searchRec(node.left, data);
        return searchRec(node.right, data);
    }

    // Delete - O(h)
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
            // node to delete found
            if (node.left == null)  return node.right;
            if (node.right == null) return node.left;

            // two children: replace with in-order successor (smallest in right subtree)
            node.data = minValue(node.right);
            node.right = deleteRec(node.right, node.data);
        }
        return node;
    }

    private int minValue(Node node) {
        while (node.left != null) node = node.left;
        return node.data;
    }

    private int maxValue(Node node) {
        while (node.right != null) node = node.right;
        return node.data;
    }

    public int min() {
        if (root == null) throw new RuntimeException("Tree is empty");
        return minValue(root);
    }

    public int max() {
        if (root == null) throw new RuntimeException("Tree is empty");
        return maxValue(root);
    }

    public int height() {
        return heightRec(root);
    }

    private int heightRec(Node node) {
        if (node == null) return 0;
        return 1 + Math.max(heightRec(node.left), heightRec(node.right));
    }

    // Traversals
    public void inOrder() {
        System.out.print("In-order:    ");
        inOrderRec(root);
        System.out.println();
    }

    private void inOrderRec(Node node) {
        if (node == null) return;
        inOrderRec(node.left);
        System.out.print(node.data + " ");
        inOrderRec(node.right);
    }

    public void preOrder() {
        System.out.print("Pre-order:   ");
        preOrderRec(root);
        System.out.println();
    }

    private void preOrderRec(Node node) {
        if (node == null) return;
        System.out.print(node.data + " ");
        preOrderRec(node.left);
        preOrderRec(node.right);
    }

    public void postOrder() {
        System.out.print("Post-order:  ");
        postOrderRec(root);
        System.out.println();
    }

    private void postOrderRec(Node node) {
        if (node == null) return;
        postOrderRec(node.left);
        postOrderRec(node.right);
        System.out.print(node.data + " ");
    }

    public static void main(String[] args) {
        BinarySearchTree bst = new BinarySearchTree();

        int[] values = {50, 30, 70, 20, 40, 60, 80};
        for (int v : values) bst.insert(v);

        bst.inOrder();
        bst.preOrder();
        bst.postOrder();

        System.out.println("Min: " + bst.min());              // 20
        System.out.println("Max: " + bst.max());              // 80
        System.out.println("Height: " + bst.height());        // 3
        System.out.println("Contains 40: " + bst.contains(40)); // true
        System.out.println("Contains 55: " + bst.contains(55)); // false

        System.out.println("\nAfter deleting 30:");
        bst.delete(30);
        bst.inOrder();
    }
}
