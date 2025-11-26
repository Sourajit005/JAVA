/* 				Write a program to print the missing vowels in a string. (*)     */
package com._01_Strings;

public class String29_MissingVowelInAString {
	public static void main(String[] args) {
		String str = "aeiouAEIOU";
		String s = "SOURAJIT";
		String res = "";
		for(int i=0; i<str.length(); i++) {
			char ch = str.charAt(i);
			if(!s.contains(ch+"")) res += ch;
		}
		System.out.println(res);
	}
}
