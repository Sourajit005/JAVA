package com._01_Strings;

public class String16_MinimumCharAndCount {
    public static void main(String[] args) {
        String s1 = "aabbbcccc";
        String s2 = "";
        int minCount = Integer.MAX_VALUE;
        char minChar = ' ';
        while (s1.length() > 0) {
            char ch = s1.charAt(0);
            s2 = s1.replace(ch + "", "");
            int count = s1.length() - s2.length();
            if (count < minCount) {
                minCount = count;
                minChar = ch;
            }
            s1 = s2;
        }
        System.out.print(minChar + "=" + minCount);
    }
}
