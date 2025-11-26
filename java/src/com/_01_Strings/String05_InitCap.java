package com._01_Strings;

public class String05_InitCap {
	public static void main(String[] args) {
		String s = "java Is easy";
		char[] ch = s.toCharArray();
		for(int i=0; i<s.length(); i++) {
			// First character OR character after a space
			if(i==0 || ch[i-1] == ' ') {
				if(ch[i] >= 'a' && ch[i] <= 'z') {
					ch[i] -= 32;
					//ch[i] = Character.toUpperCase(ch[i]);
				}
			}
		}
		System.out.println(ch);
	}
}



