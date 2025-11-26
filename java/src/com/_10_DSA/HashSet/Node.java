package com._10_DSA.HashSet;

public class Node {
	Node next;
	Object ele;
	
	Node(Object ele){
		this.ele = ele;
	}
	
	public Node(Node next, Object ele, Node prev) {
		this.next = next;
		this.ele = ele;
	}
}
