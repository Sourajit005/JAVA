package com._01_Strings;

public class String19_UniqueChar {
    public static void main(String[] args) {
        String input = "MISSISSIPPI";
        String result = "";

        while (input.length() > 0) {
            char ch = input.charAt(0);
            // Remove all occurrences of ch
            String modified = input.replace(ch + "", "");
            int count = input.length() - modified.length();

            if (count == 1) {
                result += ch;
            }
            // Remove all occurrences of this character from input
            input = modified;
        }
        System.out.println(result);
    }
}
