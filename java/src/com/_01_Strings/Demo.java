package com._01_Strings;

public class Demo {
	public static void main(String[] args) {
		String s = "java";
		char[] ch = s.toCharArray();
		System.out.println(ch[0]);
		ch[0] = 'R';
		System.out.println(s);
		System.out.println(ch);
	}
}
