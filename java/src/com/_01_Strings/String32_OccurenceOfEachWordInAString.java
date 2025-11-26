package com._01_Strings;

public class String32_OccurenceOfEachWordInAString {
	public static void main(String[] args) {
		String s = "Java is ver very easy in java";
		String[] str = s.split("");
		for(int i=0; i<str.length; i++) {
			if(str[i]=="") continue;
			int count = 1;
			for(int j=i+1; j<str.length;j++) {
				if(str[i].equals(str[j])) {
					count++;str[j]="";
				}
			}
			System.out.println(str[i]+""+count);
		}
	}
}
