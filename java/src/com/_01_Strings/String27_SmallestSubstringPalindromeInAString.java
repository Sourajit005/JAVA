package com._01_Strings;

public class String27_SmallestSubstringPalindromeInAString {
	public static void main(String[] args) {
		String s = "malayalam";
		String smallest = s;
		for(int i=0; i<s.length(); i++) {
			for(int j=i+1; j<s.length(); j++) {
				String str = s.substring(i, j);
				if(isPalindrome(str))
					if(str.length()<smallest.length())
						smallest = str;
			}
		}
		System.out.println(smallest);
	}
	public static boolean isPalindrome(String s) {
		int left = 0, right = s.length()-1;
		while(left<right) {
			if(s.charAt(left)!=s.charAt(right))
				return false;
			left++;right--;
		}
		return true;
	}
}
