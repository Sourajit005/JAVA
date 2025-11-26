package com._13_CollectionFramework;

import java.util.*;
public class Ques1_Map{
	public static void main(String[] args) {
	    String s = "banana";
	    Map<Character, String> m = new LinkedHashMap<Character, String>();
	    for(int i=0; i<s.length(); i++){
	    	char ch = s.charAt(i);
	    	if(!m.containsKey(ch))
	    		m.put(ch, i + "");
	    	else
	    		m.put(ch, m.get(ch) + "," + i);
	    }
	    System.out.println(m);
	}
}


