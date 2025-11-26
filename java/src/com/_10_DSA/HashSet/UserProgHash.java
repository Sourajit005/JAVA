package com._10_DSA.HashSet;

public class UserProgHash {
	public static void main(String[] args) {
		HashSet h = new HashSet();
		h.add(10);
		h.add(20);
		h.add(30);
		h.add(40);
		h.add(50);
		h.add(30);
		h.add(10);
		h.remove(30);
		System.out.println(h.size());
		h.display();
	}
}
