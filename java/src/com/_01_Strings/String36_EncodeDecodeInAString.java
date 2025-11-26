package com._01_Strings;

public class String36_EncodeDecodeInAString {
	public static void main(String[] args) {
		System.out.println(decode("abc", 2));
	}
	public static String encode(String s, int n) {
		char[] ch = s.toCharArray();
		for(int i=0; i<ch.length; i++) {
			if(ch[i]>='a' && ch[i]<='z')
				// For uppercase letters: shift character by 'n' positions forward (encoding)
			    // %26 -> ensures rotation stays within A–Z (26 letters)
			    // +26)%26 -> ensures result is positive (handles negative shifts)
			    // +'A' -> converts back to actual ASCII value of uppercase letter
				ch[i]=(char)(((((ch[i]+n-'a')%26)+26)%26)+'a');
			else if (ch[i]>='A' && ch[i]<='Z')
				ch[i]=(char)(((((ch[i]+n-'A')%26)+26)%26)+'A');
		}
		return new String(ch);
	}
	public static String decode(String s, int n) {
		char[] ch = s.toCharArray();
		for(int i=0; i<ch.length; i++) {
			if(ch[i]>='a' && ch[i]<='z')
				// For uppercase letters: shift character by 'n' positions backward (decoding)
			    // Subtract 'n' to reverse the encoding process
			    // %26 and +26)%26 -> handle wrap-around and negative values
			    // +'A' -> brings result back to uppercase alphabet range
				ch[i]=(char)(((((ch[i]-n-'a')%26)+26)%26)+'a');
			else if (ch[i]>='A' && ch[i]<='Z')
				ch[i]=(char)(((((ch[i]-n-'A')%26)+26)%26)+'A');
		}
		return new String(ch);
	}
}
