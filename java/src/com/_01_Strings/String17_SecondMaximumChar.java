package com._01_Strings;

public class String17_SecondMaximumChar {
    public static void main(String[] args) {
        String s1 = "aabbabaccc";
        String s2 = "";

        int maxCount = 0;
        int maxSCnt = 0;
        char maxChar = ' ';
        char maxSChar = ' ';

        while (s1.length() > 0) {
            char ch = s1.charAt(0);
            s2 = s1.replace(ch + "", "");  // remove all occurrences of ch
            int count = s1.length() - s2.length();

            // update max and second max
            if (count > maxCount) {
                // shift current max to second max
                maxSCnt = maxCount;
                maxSChar = maxChar;

                maxCount = count;
                maxChar = ch;
            } else if (count > maxSCnt && count < maxCount) {
                maxSCnt = count;
                maxSChar = ch;
            }

            s1 = s2;
        }

        System.out.println("Maximum Occurring Character: " + maxChar + " = " + maxCount);
        System.out.println("Second Maximum Character: " + maxSChar + " = " + maxSCnt);
    }
}
