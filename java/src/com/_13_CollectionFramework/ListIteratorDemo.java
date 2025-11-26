package com._13_CollectionFramework;

import java.util.Arrays;
import java.util.List;
import java.util.ListIterator;

public class ListIteratorDemo {
	public static void main(String[] args) {
		List<Integer> l = Arrays.asList(10,20,30,40,50,60);
		ListIterator<Integer> i = l.listIterator();
		while(i.hasNext()) System.out.print(i.next() + " ");
		System.out.println();
		while(i.hasPrevious()) System.out.print(i.previous() + " ");
		System.out.println();
	}
}
