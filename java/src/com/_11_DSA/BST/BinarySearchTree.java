package com._11_DSA.BST;

import java.util.ArrayDeque;
import java.util.Queue;

public class BinarySearchTree {
	Node root;
	int count = 0;
	boolean flag;
	
	public boolean add(int key) {
		flag = true;
		root = add(root, key);
		return flag;
	}
	
	public int size() {
		return count;
	}
	
	public Node add(Node n, int key) {
		if(n==null) {
			n = new Node(key);
			count++;
			return n;
		}
		if(key<n.key) { 
			n.left = add(n.left, key);
		}
		else if(key>n.key) {
			n.right = add(n.right, key);
		} 
		else {
			flag = false;
		}
		return n;
	}
	
	//contains in BST
	public Node contains(Node n, int key) {
	    if (n == null) {
	        return null;
	    }
	    if (key == n.key) {
	        return n;
	    } else if (key < n.key) {
	        return contains(n.left, key);
	    } else {
	        return contains(n.right, key);
	    }
	}

	
	//insert in BST
	public Node insert(Node n, int key) {
	    if (n == null) {
	        n = new Node(key);
	        count++;
	        return n;
	    }
	    if (key < n.key) {
	        n.left = insert(n.left, key);
	    }
	    else if (key > n.key) {
	        n.right = insert(n.right, key);
	    }
	    return n; 
	}
	
	//BFS - levelOrder Traversal
	public void levelOrder() {
	    if (root == null) return;   
	    Queue<Node> q = new ArrayDeque<>();
	    q.add(root);

	    while (!q.isEmpty()) {
	        Node n = q.poll();
	        System.out.print(n.key + " ");  
	        if (n.left != null) q.add(n.left);
	        if (n.right != null) q.add(n.right);
	    }
	}
	
	//DFS _ pre-order Traversal(root, left, right)
	public void preOrder() {
		preOrder(root);
	}
	public void preOrder(Node n) {
		if(n==null) 
			return;
		System.out.print(n.key + " ");
		preOrder(n.left);
		preOrder(n.right);
	}
	
	//DFS _ in-order Traversal(left, root, right)
	public void inOrder() {
		inOrder(root);
	}
	public void inOrder(Node n) {
	    if (n == null) return;
	    inOrder(n.left);
	    System.out.print(n.key + " ");
	    inOrder(n.right);
	}
	
	//DFS _ post-order Traversal(left, right, root)
	public void postOrder() {
		postOrder(root);
	}
	public void postOrder(Node n) {
		if(n==null) return;
		postOrder(n.left);
		postOrder(n.right);
		System.out.print(n.key + " ");
	}
	
	public void remove(int key) {
		remove(root, key);
	}
	
	public Node remove(Node n, int key) {
		if(n == null) 
			return n;
		if(key < n.key) 
			n.left = remove(n.left, key);
		else if(key > n.key) 
			n.right = remove(n.right, key);
		else {
			if(n.left == null && n.right==null) {
				return null;
			}
			else if(n.left == null) {
				count--;
				return n.right;
			}
			else if(n.right == null) {
				count--;
				return n.left;
			}
			else {
				n.key = minEle(n.right);
				n.right = remove(n.right, n.key);
			}
		}
		return n;
	}
	
	public int minEle(Node n) {
		int key = n.key;
		while(n.left != null) {
			key = n.left.key;
			n = n.left;
		}
		return key;
	}
}
