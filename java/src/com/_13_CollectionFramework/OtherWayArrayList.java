package com._13_CollectionFramework;

import java.util.Arrays;
import java.util.List;

public class OtherWayArrayList {
	public static void main(String[] args) {
		List<Integer> l = Arrays.asList(10, 20, 30, 40, 50);
		System.out.println(l);
		for(int i=0; i<l.size(); i++) {
			System.out.print(l.get(i) + " ");
		}
		System.out.println("===================");
		for(Object n : l)
			System.out.print(n + " ");
	}
}


