package com._13_CollectionFramework;


import java.util.ArrayList;
import java.util.List;

public class Test {
	public static void main(String[] args) {
		List a = new ArrayList();
		a.add(10);
		a.add(10);
		a.add(5.0);
		a.add(true);
		a.add('S');
		a.add("java");
		a.add(7.7f);
		
		List b = new ArrayList();
		b.addAll(a);
		b.add(50);
		b.add(60);
		b.add(70);
		System.out.println(b.contains(70)); //true
		b.remove("java"); // as it is removed so the containsAll will be false
		//b.removeAll(a);
		b.retainAll(a);//Retains only the elements in this list that are contained in the specified collection (optional operation). In other words, removes from this list all of its elements that are not contained in the specified collection.
		System.out.println(b.containsAll(a));
		System.out.println(a);
		System.out.println(b);
		
	}
}
