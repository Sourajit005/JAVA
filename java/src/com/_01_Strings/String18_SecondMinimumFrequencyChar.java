package com._01_Strings;

import java.util.Scanner;

public class String18_SecondMinimumFrequencyChar {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a string: ");
        String s = sc.nextLine().toLowerCase(); // case insensitive

        int[] freq = new int[256]; // ASCII character frequencies

        // Count frequency of each character
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            if (ch != ' ') { // ignore spaces
                freq[ch]++;
            }
        }

        // Find min and second min frequency
        int min = Integer.MAX_VALUE;
        int secondMin = Integer.MAX_VALUE;
        char minChar = '\0';
        char secondMinChar = '\0';

        for (int i = 0; i < 256; i++) {
            if (freq[i] > 0) { // only consider present characters
                if (freq[i] < min) {
                    secondMin = min;
                    secondMinChar = minChar;

                    min = freq[i];
                    minChar = (char) i;
                } else if (freq[i] > min && freq[i] < secondMin) {
                    secondMin = freq[i];
                    secondMinChar = (char) i;
                }
            }
        }

        if (secondMin == Integer.MAX_VALUE)
            System.out.println("No second minimum frequency character found!");
        else
            System.out.println("Second minimum frequency character: " + secondMinChar + " → " + secondMin);

        sc.close();
    }
}
