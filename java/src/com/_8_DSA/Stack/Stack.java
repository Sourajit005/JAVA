/*
  STACK follows LIFO. Last In First Out.
  all the methods in class are:
  push();
  size();
  isEmpty();
  peek();
  pop();
  
 */

package com._8_DSA.Stack;

public class Stack {
	Node head = null;
	int count = 0;
	
	public void push(Object ele) {
		Node n = new Node(ele);
		if(head == null) {
			head = n;
			count++;
			return;
		}
		n.next = head;
		head = n;
		count++;
	}
	
	public int size() {
		return count;
	}
	
	public boolean isEmpty() {
		return count==0;
	}
	
	public Object peek() {
		if (head == null) {
	        System.out.println("Stack is Empty!");
	        return null;
	    }
		return head.ele;
	}
	
	public Object pop() {
		if (head == null) {
	        System.out.println("Stack Underflow!");
	        return null;
	    }
		Object key = head.ele;
		head = head.next;
		count--;
		return key;
	}
	
}
