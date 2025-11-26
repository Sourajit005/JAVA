//Replace each occurrence with its index of appearance among repeated character. (*)
package com._01_Strings;

import java.util.Scanner;

public class String20_ReplaceRepeatsCnt {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);

        System.out.print("Enter the string: ");
        String input = s.nextLine();   
        
        String result = "";

        for (int i = 0; i < input.length(); i++) {
            char ch = input.charAt(i);

            if (ch == ' ') {
                result = result + ' ';
                continue;
            }

            // Count how many times this character has appeared so far
            int count = 0;
            for (int j = 0; j <= i; j++) {
                if (input.charAt(j) == ch) {
                    count++;
                }
            }

            // Check total number of occurrences of this character in the whole string
            int totalCount = input.length() - input.replace(ch + "", "").length();

            if (totalCount > 1) {
                result = result + count;
            } else {
                result = result + ch;
            }
        }

        System.out.println(result);
        s.close();
    }
}

