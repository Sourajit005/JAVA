package com._11_DSA.BST;

public class LCA_BST {

    /**
     * Recursive function to find LCA.
     * Logic: 
     * - If both keys are smaller than root, LCA is in Left.
     * - If both keys are greater than root, LCA is in Right.
     * - Otherwise, we are at the split point (LCA).
     */
    public static Node findLCA(Node root, int n1, int n2) {
        if (root == null) {
            return null;
        }

        // If both n1 and n2 are smaller than root, then LCA lies in left
        if (n1 < root.key && n2 < root.key) {
            return findLCA(root.left, n1, n2);
        }

        // If both n1 and n2 are greater than root, then LCA lies in right
        if (n1 > root.key && n2 > root.key) {
            return findLCA(root.right, n1, n2);
        }

        // If we reach here, it means one key is smaller and the other is greater
        // (or one key is equal to the root), so this Node is the LCA.
        return root;
    }

    public static void main(String[] args) {
        // Creating a sample BST for testing
        //       20
        //      /  \
        //     8    22
        //    / \
        //   4  12
        //      / \
        //     10 14

        Node root = new Node(20);
        root.left = new Node(8);
        root.right = new Node(22);
        root.left.left = new Node(4);
        root.left.right = new Node(12);
        root.left.right.left = new Node(10);
        root.left.right.right = new Node(14);

        // Test Case 1
        int n1 = 10, n2 = 14;
        Node t = findLCA(root, n1, n2);
        System.out.println("LCA of " + n1 + " and " + n2 + " is " + (t != null ? t.key : "null"));

        // Test Case 2
        n1 = 14; 
        n2 = 8;
        t = findLCA(root, n1, n2);
        System.out.println("LCA of " + n1 + " and " + n2 + " is " + (t != null ? t.key : "null"));

        // Test Case 3
        n1 = 10; 
        n2 = 22;
        t = findLCA(root, n1, n2);
        System.out.println("LCA of " + n1 + " and " + n2 + " is " + (t != null ? t.key : "null"));
    }
}