package com._06_DSA.LinkedList;

public class UserProgLL {
	public static void main(String[] args) {
		LinkedList l = new LinkedList();
		l.add(10);
		l.add(20);
		l.add(30);
		l.add(40);
		l.add(50);
		l.add(10);
		l.add(20);
		l.add(30);
		l.addFirstInHead(5);
		l.addLastInTail(55);
		l.addIndex(29, 4);
		
		l.display();
		l.contains(40);
		l.reverseLL();
	}
}
