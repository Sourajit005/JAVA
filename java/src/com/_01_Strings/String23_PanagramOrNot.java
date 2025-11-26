					/* PANAGRAM means string has all the vowels or not */

package com._01_Strings;

//public class String23_PanagramOrNot {
//	public static void main(String[] args) {
//        String str = "The quick brown fox jumps over the lazy dog";
//        str = str.toLowerCase(); // convert to lowercase
//        boolean[] alphabet = new boolean[26]; // to mark presence of a-z
//
//        for (int i = 0; i < str.length(); i++) {
//            char ch = str.charAt(i);
//            if (ch >= 'a' && ch <= 'z') {
//                alphabet[ch - 'a'] = true; // mark this letter as found
//            }
//        }
//
//        boolean isPangram = true;
//
//        // check if all letters were found
//        for (int i = 0; i < 26; i++) {
//            if (!alphabet[i]) {
//                isPangram = false;
//                break;
//            }
//        }
//
//        if (isPangram) {
//            System.out.println("The given string is a Pangram.");
//        } else {
//            System.out.println("The given string is NOT a Pangram.");
//        }
//    }
//}

public class String23_PanagramOrNot{
	public static void main(String[] args) {
		String s = "a Quick brown fox jumps over the lazy dog";
		System.out.println(isPanagram(s));
	}
	public static boolean isPanagram(String s) {
		s = s.toLowerCase();
		if(s.length() < 26) {
			return false;
		}
		for(char ch = 'a'; ch <= 'z'; ch++) {
			if(!s.contains(ch + ""))
				return false;
		}
		return true;
	}
}