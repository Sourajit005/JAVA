package com._01_Strings;

import java.util.Scanner;

public class String10Assignment_NumberOfOccurrencesOfChar {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a string: ");
        String s = sc.nextLine();  // dynamic input

        String res = "";
        char[] ch = s.toCharArray();
    
        for (int i = 0; i < s.length(); i++) {
            if (ch[i] == '\u0000') continue;  // skip already counted characters
            int count = 1; // count the current character itself
            
            for (int j = i + 1; j < s.length(); j++) {
                if (ch[i] == ch[j]) {
                    ch[j] = '\u0000'; // mark duplicate
                    count++;          // increment count
                }
            }
            res += ch[i];  // optional: to create string without duplicates
            System.out.println(ch[i] + " occurs " + count + " times");
        }
        sc.close();
    }
}
