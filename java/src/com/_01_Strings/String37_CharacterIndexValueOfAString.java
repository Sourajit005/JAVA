package com._01_Strings;

import java.util.Scanner;

public class String37_CharacterIndexValueOfAString {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a string: ");
        String s = sc.nextLine();

        // Loop through each character
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);

            // Skip already processed characters
            if (s.indexOf(ch) != i) continue;

            System.out.print(ch + " = ");

            // Print all indexes of this character
            boolean first = true;
            for (int j = 0; j < s.length(); j++) {
                if (s.charAt(j) == ch) {
                    if (!first) System.out.print(",");
                    System.out.print(j);
                    first = false;
                }
            }
            System.out.println();
        }

        sc.close();
    }
}
