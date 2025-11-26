package com._13_CollectionFramework;

import java.util.ArrayDeque;
import java.util.Queue;

public class QueueDemo {
	public static void main(String[] args) {
		Queue<Character> q = new ArrayDeque<Character>();
		q.add('S');
		q.add('O');
		q.add('U');
		q.add('R');
		q.add('A');
		q.add('J');
		q.add('I');
		q.add('T');
		
		while(!q.isEmpty()) {
			System.out.print(q.poll());
		}
	}
}
