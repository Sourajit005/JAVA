package com._13_CollectionFramework;

import java.util.HashSet;
import java.util.Set;

public class HashSetDemo {
	public static void main(String[] args) {
		Set<String> s = new HashSet<String>();
		s.add("Ramu");
		s.add("Hari");
		s.add("Rani");
		s.add(null);
		s.add("Hari");
		s.add("Rani");
		s.add("Ramu");
		s.add("Hari");
		s.add("Ramu");
		s.add("Hari");
		s.add("Rani");
		s.add("Ramu");
		s.add(null);

		for(String str : s) {
			System.out.println(str);
		}
	}
}
