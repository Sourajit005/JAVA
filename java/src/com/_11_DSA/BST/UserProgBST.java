package com._11_DSA.BST;

public class UserProgBST {
	public static void main(String[] args) {
		BinarySearchTree b = new BinarySearchTree();
		b.add(50);
		b.add(30);
		b.add(70);
		b.add(10);
		b.add(40);
		b.add(60);
		b.add(90);
		System.out.println("Size of BST: " + b.size());
		//BFS - levelOrder Traversal
		System.out.print("Level Order:   ");
		b.levelOrder();
		System.out.println();
		//DFS - preOrder Traversal
		System.out.print("Pre-order:     ");
		b.preOrder();
		System.out.println();
		//DFS - inOrder Traversal
		System.out.print("In-order:      ");
		b.inOrder();
		System.out.println();
		//DFS - postOrder Traversal
		System.out.print("Post-order:    ");
		b.postOrder();
		System.out.println();
		
		//Remove
		b.remove(50);
		System.out.print("Level Order:   ");
		b.levelOrder();
		
	}
	
}
