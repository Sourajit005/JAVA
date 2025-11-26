package com._01_Strings;

public class String34_PrintPermutationsOfString {
	public static void main(String[] args) {
		String s = "abc";
		isPermutation(s, 0, s.length()-1);
	}
	public static void isPermutation(String s, int st, int end) {// recursive way
		if(st == end) {
			System.out.println(s); return;
		}
		for(int i=st; i<=end; i++) {
			String s1 = swap(s,st,i);
			isPermutation(s1, st+1, end);
		}
	}
	public static String swap(String s, int i, int j) {
		char[] ch = s.toCharArray();//String to array of characters
		char temp = ch[i]; //swap method
		ch[i] = ch[j];
		ch[j] = temp;
		return new String(ch); //store the characters in a string
	}
}
