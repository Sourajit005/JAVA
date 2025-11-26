package com._01_Strings;

public class String13_AnagramRecursion {

    // Recursive function to check if two strings are anagrams
    public static boolean isAnagram(String s, String t) {
        // Base case: if lengths differ, not an anagram
        if (s.length() != t.length()) return false;

        // Base case: if both strings are empty, they are anagrams
        if (s.length() == 0 && t.length() == 0) return true;

        // Take first character of s
        char ch = s.charAt(0);

        // Find the index of ch in t
        int index = t.indexOf(ch);

        // If character not found, not an anagram
        if (index == -1) return false;

        // Remove ch from both strings and call recursively
        String newS = s.substring(1);
        String newT = t.substring(0, index) + t.substring(index + 1);

        return isAnagram(newS, newT);
    }

    // Main method to test
    public static void main(String[] args) {
        System.out.println(isAnagram("katak", "takak")); // ✅ true
        System.out.println(isAnagram("listen", "silent")); // ✅ true
        System.out.println(isAnagram("hello", "world")); // ❌ false
    }
}
