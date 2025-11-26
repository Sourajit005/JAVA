package com._03_ArraysComparable;

import java.util.Arrays;

public class MobileDriver {
	public static void main(String[] args) {
		Mobile m1 = new Mobile("oppo", 12, 512, "yellow");
		Mobile m2 = new Mobile("lava", 6, 64, "red");
		Mobile m3 = new Mobile("samsung", 6, 1024, "grey");
		Mobile m4 = new Mobile("realme", 12, 356, "pink");
		
		Mobile []m = {m1, m2, m3, m4};
		Arrays.sort(m);
		
		for(Mobile a : m) {
			System.out.println(a);
		}
		
	}
}
