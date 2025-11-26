package com._13_CollectionFramework;

import java.util.Map;
import java.util.TreeMap;

public class TreeHashMapDemo {
	public static void main(String[] args) {
		Map<String, Integer> m = new TreeMap<>();
		m.put("Sravs", 7);
		m.put("Arch", 8);
		m.put("Arthi", 5);
		m.put("Bunny", 1);
		m.put("Maha", 2);
		m.put("Ayvak", 0);
		
		System.out.println(m);
	}
}
