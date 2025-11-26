package com._01_Strings;

import java.util.Scanner;
public class String08Assignment_ConvVowelToUnderscore {
    public static boolean isVowel(char ch) {
        return ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u' ||
               ch == 'A' || ch == 'E' || ch == 'I' || ch == 'O' || ch == 'U';
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a string: ");
        String s = sc.nextLine();
        int vowelCount = 0;
        for (int i = 0; i < s.length(); i++) {
            if (isVowel(s.charAt(i))) {
                vowelCount++;
            }
        }
        if (vowelCount >= 3) {
            String res = "";
            for (int i = 0; i < s.length(); i++) {
                char ch = s.charAt(i);
                if (isVowel(ch)) {
                    res = res + "_";
                } else {
                    res = res + ch;
                }
            }
            System.out.println("Modified string: " + res);
        } else {
            System.out.println("The string will remain same.");
        }
        sc.close();
    }
}

