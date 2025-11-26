package com._01_Strings;

//reverseAString
public class randomPurunaNotes {
	public static void main(String[] args) {
		String s = "Sourajit";
		String  r = "" ;
		for(int i=s.length()-1; i>=0; i--) {
			r += s.charAt(i);
		}
		System.out.print(r);
	}
}

