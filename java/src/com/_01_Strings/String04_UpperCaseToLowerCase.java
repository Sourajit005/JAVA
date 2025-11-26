package com._01_Strings;

public class String04_UpperCaseToLowerCase {
	public static void main(String[] args) {
		String s = "JaVa";
		char[] ch = s.toCharArray();
		for(int i=0; i<s.length(); i++) {
			if(ch[i]>='A' && ch[i]<='Z') ch[i]+=32;
			else if(ch[i]>='a' && ch[i]<='z') ch[i]-=32;
		}
		System.out.println(s); //JaVa
		System.out.println(ch);//jAvA
	}
}
