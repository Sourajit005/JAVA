package com._7_DSA.DoubleLinkedList;

public class DoubleLinkedList {
	Node head;
	int count = 0;
	Node tail;
	
	public void add(Object ele) {
		Node n = new Node(ele);
		if(head==null) {
			head = n;
			count++;
			return;
		}
		Node curr = head;
		while(curr.next != null) {
			curr = curr.next;  
		}
		curr.next = n;
		n.prev = curr;
		count++;
		tail = n;
	}
	
	public void addNodeToFirst(Object ele) {
		Node n = new Node(ele);
		n.next = head;
		head.prev = n;
		head = n;
		count++;
	}
	
	public void addNodeToLast(Object ele) {
		Node n = new Node(ele);
		tail.next = n;
		n.prev = tail;
		tail = n;
		count++;
	}
	
	public int size() {
		return count;
	}
	
	public boolean isEmpty() {
		return count == 0;
	}
	
	public void display() {
		Node curr = head;
		while(curr!=null) {
			System.out.println(curr.ele);
			curr = curr.next;
		}
	}
	
	public void revDisplay() {
		Node curr = tail;
		while(curr != null) {
			System.out.print(curr.ele + " ");
			curr = curr.prev;
		}
	}
	
	public boolean contains(Object key) {
		Node curr = head;
		while(curr!=null) {
			if(curr.ele.equals(key)) {
				return true;
			}
			curr = curr.next;
		}
		return false;
	}
	
	public Object get(int index) {
		if(index < 0 || index >= size()) {
			throw new ArrayIndexOutOfBoundsException();
		}
		Node curr = head;
		for(int i=1; i<=index; i++) {
			curr = curr.next;
		}
		return curr.ele;
	}
	
	public void addIndex(Object ele, int index) {
		if(index<0 || index>size()) {
			throw new IndexOutOfBoundsException();
		}
		Node n = new Node(ele);
		if(index==0) {
			addNodeToFirst(ele);
			return;
		}
		if(index==size()) {
			addNodeToLast(ele);
			return;
		}
		Node curr = head;
		for(int i=1; i<index; i++) {
			curr = curr.next;
		}
		curr.next.prev = n;
		n.next = curr.next;
		n.prev = curr;
		curr.next = n;
		count++;
	}
	
	public void removeFirst() {
		head = head.next;
		head.prev = null;
		count--;
	}
	
	public void removeLast() {
		tail = tail.prev;
		tail.next = null;
		count--;
	}
	
	public void remove(int index) {
		if(index<0 || index>= size()) {
			throw new IndexOutOfBoundsException();
		}
		if(index == 0) {
			removeFirst();
			return;
		}
		if(index == size()-1) {
			removeLast();
			return;
		}
		Node curr = head;
		for(int i=1; i<index; i++) {
			curr = curr.next;
		}
		curr.next.next.prev = curr;
		curr.next = curr.next.next;
		count--;
	}
}
