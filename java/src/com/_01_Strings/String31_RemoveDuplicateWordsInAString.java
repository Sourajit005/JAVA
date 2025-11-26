package com._01_Strings;

public class String31_RemoveDuplicateWordsInAString {
	public static void main(String[] args) {
		String s = "Java is very very easy java";
		String res = "";
		String[] str = s.split(""); //SYNTAX: String[] parts = str.split(String regex);
		for(int i=0; i<str.length;i++) {
			if(!res.contains(str[i])) res+=str[i]+"";
		System.out.println();
		}
	}
}
