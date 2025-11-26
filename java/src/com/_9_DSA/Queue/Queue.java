/*
 All the methods present in Queue:
 add();
 size();
 isEmpty();
 peek();
 poll()/
 */

package com._9_DSA.Queue;

public class Queue {
	Node head = null;
	int count = 0;
	
	public void add(Object ele) {
		Node n = new Node(ele);
		if(head == null) {
			head = n;
			count++;
			return;
		}
		Node curr = head;
		while(curr.next != null) {
			curr = curr.next;
		}
		curr.next = n;
		count++;
	}
	
	public int size() {
		return count;
	}
	
	public boolean isEmpty() {
		return count==0;
	}
	
	public Object peek() {
		if(head==null) {
			System.out.println("Queue is Empty?");
			return null;
		}
		return head.ele;
	}
	
	public Object poll() {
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

