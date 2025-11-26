//WAP To check if 2strings are Anagram or not. **
package com._01_Strings;
/*
import java.util.Scanner;
public class String12_Anagram {
	
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter first string: ");
		String s1 = sc.nextLine();
		System.out.println("Enter second string: ");
		String t1 = sc.nextLine();
		System.out.println(isAnagram(s1, t1) ? "Strings are anagrams." : "Strings are not anagrams");
		sc.close();
	}
	public static boolean isAnagram(String s1, String t1) {
		s1 = s1.toLowerCase(); // will make the string LowerCased
		t1 = t1.toLowerCase(); // will make the string LowerCased
		while(true) {
			if(s1.length()!=t1.length()) return false;
			if(s1.length()==0 && t1.length()==0) return true;
			char ch = s1.charAt(0);
			s1 = s1.replace(ch+"", "");
			t1 = t1.replace(ch+"", "");
		}
	}
}
*/

import java.util.Scanner;

public class String12_Anagram{
    public boolean isAnagram(String s, String t) {
        if (s.length() != t.length()) return false;

        int[] count = new int[26];

        for (char c : s.toCharArray()) count[c - 'a']++;
        for (char c : t.toCharArray()) count[c - 'a']--;

        for (int freq : count) {
            if (freq != 0) return false;
        }
        return true;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter first string: ");
        String s = scanner.nextLine().toLowerCase();

        System.out.print("Enter second string: ");
        String t = scanner.nextLine().toLowerCase();

        String12_Anagram solution = new String12_Anagram();
        boolean result = solution.isAnagram(s, t);

        if (result) {
            System.out.println("The strings are anagrams.");
        } else {
            System.out.println("The strings are not anagrams.");
        }

        scanner.close();
    }
}




