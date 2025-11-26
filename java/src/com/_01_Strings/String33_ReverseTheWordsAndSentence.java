package com._01_Strings;

public class String33_ReverseTheWordsAndSentence {
	public static void main(String[] args) {
		String s = "Java is very easy";
		String[] str = s.split(""); // split the sentence to word
		//splits a string into multiple parts (substrings) based on a delimiter (separator) 
		// 		and returns an array of strings
		for(int i=0; i<str.length; i++) {
			System.out.println(rev(str[i])+"");
		}
	}
	public static String rev(String s) {
		String res = "";
		for(int i=s.length()-1;i>=0;i--) {
			res += s.charAt(i);//character at a specific index in a string
		}
		return res;
	}
}
