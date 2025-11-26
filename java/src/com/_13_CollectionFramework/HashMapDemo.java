package com._13_CollectionFramework;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

public class HashMapDemo {
	public static void main(String[] args) {
		Map<Integer, String> m = new HashMap<Integer, String>();
		m.put(18,  "Virat");
		m.put(10, "Thala");
		m.put(7, "Thala");
		m.put(1, "KL");
		m.put(7, "Dhoni");
		Set<Integer> s = m.keySet(); //returns key values in type of set
		Iterator<Integer>i = s.iterator();
		while(i.hasNext()) {
			int k = i.next();
			System.out.println(k + "=" + m.get(k));
			//System.out.println(m.get(i.next()));//will give values as output
		}
		//----------------------------------------------------
		System.out.println(m.get(18));
		System.out.println(m.containsKey(17));//does the map contain this key

		System.out.println(m);//gives the whole map as output as a string
	}
}
