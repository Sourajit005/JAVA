package com._01_Strings;

public class String24_substring {
    public static void main(String[] args) {
        // Declare and initialize a string
        String s = "jspiders";

        // substring(startIndex, endIndex)
        // Extracts characters from index 'startIndex' up to (but NOT including) 'endIndex'
        System.out.println(s.substring(0, 3)); // prints "jsp"

        // substring(startIndex)
        // Extracts substring from given index to the END of the string
        System.out.println(s.substring(3));    // prints "iders"
    }
}
