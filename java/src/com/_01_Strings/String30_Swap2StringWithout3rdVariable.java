package com._01_Strings;

public class String30_Swap2StringWithout3rdVariable {
	public static void main(String[] args) {
		String s1 = "Sourajit";
		String s2 = "Best";
		System.out.println("Before Swapping..");
		System.out.println("s1: " + s1);
		System.out.println("s2: " + s2);
		s2 = s1.substring(0, s1.length()-s2.length());
		s1 = s1.substring(s2.length());
		System.out.println("After swapping...");
		System.out.println("s1: " + s1);
		System.out.println("s2: " + s2);
	}
}
