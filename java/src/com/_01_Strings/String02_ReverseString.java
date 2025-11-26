package com._01_Strings;

import java.util.Scanner;

public class String02_ReverseString {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a string: ");
        String s = sc.nextLine();
        String rev = "";
        for (int i = s.length() - 1; i >= 0; i--) {
            rev += s.charAt(i);// Append each character to "rev" in reverse order
        }
        System.out.println("Reversed String: " + rev);
        sc.close();
    }
}
