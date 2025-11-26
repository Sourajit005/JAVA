package com._13_CollectionFramework;

import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

public class IteratorDemo {
	public static void main(String[] args) {
		Set<Integer> s = new HashSet<Integer>();
		s.add(1);
		s.add(2);
		s.add(3);
		s.add(4);
		s.add(5);
		s.add(6);
		Iterator<Integer> i = s.iterator();
		while(i.hasNext()) {
			int n = i.next();
			if(n%2==0)
				i.remove();
		}
		System.out.print(s);
	}
}
