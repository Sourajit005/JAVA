package com._13_CollectionFramework;

import java.util.Deque;
import java.util.LinkedList;

public class DequeueDemo {
	public static void main(String[] args) {
		Deque<Integer> d = new LinkedList<Integer>();
		d.add(10);
		d.add(20);
		d.add(30);
		d.add(40);
		d.add(50);
		System.out.println(d.pollFirst());//10
		System.out.println(d.pollLast()); //50
	}
}