package com._13_CollectionFramework;

import java.util.LinkedHashMap;
import java.util.Map;

public class Ques2_Map {
    public static void main(String[] args) {
    	System.out.println(convert(1215));
    }
    
    public static String convert(int num) {
		Map<Integer, String> m = new LinkedHashMap<>();
        m.put(1000, "M");
        m.put(900, "CM");
        m.put(500, "D");
        m.put(400, "CD");
        m.put(100, "C");
        m.put(90, "XC");
        m.put(50, "L");
        m.put(40, "XL");
        m.put(10, "X");
        m.put(9, "IX");
        m.put(5, "V");
        m.put(4, "IV");
        m.put(1, "I");
    	
        String res = "";
        int[] a = {1000, 900, 500, 400, 100, 90, 50, 40, 10, 9, 5, 4, 1};
        for(int value : a) {
        	while(num >= value) {
        		res += m.get(value);
        		num -= value;
        	}
        }
        return res;
    }

}

