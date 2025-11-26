package com._01_Strings;

import java.util.Scanner;

public class String11_RemoveVowelsFromWords {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a string: ");
		String s = sc.nextLine();
		String res = "";
		for(int i = 0;i <s.length(); i++) {
			char ch = s.charAt(i);
			if (!(ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u' ||
	                  ch == 'A' || ch == 'E' || ch == 'I' || ch == 'O' || ch == 'U')) {
	                res += ch; // concatenate nonVowel letters
			}
		}
		System.out.println("String after removing vowels: " + res);
		sc.close();
	}
}
