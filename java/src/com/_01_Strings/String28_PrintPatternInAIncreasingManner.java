package com._01_Strings;

public class String28_PrintPatternInAIncreasingManner {
	public static void main(String[] args) {
		String s = "RAM";
		for(int i=1;i<=s.length();i++) {
			String str = s.substring(0,i);
			System.out.println(str);
		}
	}
}
