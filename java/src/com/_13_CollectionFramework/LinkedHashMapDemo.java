package com._13_CollectionFramework;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;

public class LinkedHashMapDemo {
	public static void main(String[] args) {
		Map<Character, String> m = new LinkedHashMap<Character, String>();
		m.put('A', "SaiRam");
		m.put('E', "Bhoomi");
		m.put('I', "DevaSena");
		m.put('O', "Falgami");
		m.put('U', "Abari");
		
		Set<Entry<Character, String>> s = m.entrySet();
		for(Entry<Character, String> e : s)
			System.out.println(e);
	}
}
