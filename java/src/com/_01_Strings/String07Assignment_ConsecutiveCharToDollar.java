package com._01_Strings;

import java.util.Scanner;

public class String07Assignment_ConsecutiveCharToDollar {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a string: ");
        String s = sc.nextLine();

        String res = "";
        for (int i = 0; i < s.length(); i++) {
            if (i + 1 < s.length() && s.charAt(i) == s.charAt(i + 1)) {
                res = res + s.charAt(i) + "$";
                i++; //Skip next consecutive char
            } else {
                res = res + s.charAt(i);
            }
        }
        System.out.println("Modified string: " + res);
        sc.close();
    }
}
