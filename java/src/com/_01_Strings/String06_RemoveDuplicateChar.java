package com._01_Strings;

//public class String06_RemoveDuplicateChar {
//	public static void main(String[] args) {
//		String s = "javadev";
//		String res = "";
//		char[] ch = s.toCharArray();
//		for(int i=0; i<s.length(); i++) {
//			if(ch[i]=='\u0000') continue;
//			for(int j=i+1; j<s.length(); j++) {
//				if(ch[i]==ch[j]) ch[j] = '\u0000';
//			}
//			res += ch[i];
//		}
//		System.out.println(res);
//	}
//}

import java.util.Scanner;
public class String06_RemoveDuplicateChar{
	public static void main(String[] args) {
		System.out.println("Enter the String: ");
		Scanner sc = new Scanner(System.in);
		String s = sc.nextLine();
		String res = "";
		for(int i=0; i<s.length(); i++) {
			char ch = s.charAt(i);
			if(res.indexOf(ch)==-1)
				res+=ch;
		}
		System.out.println("After removing duplicates: " + res); 		
		sc.close();
	}
}