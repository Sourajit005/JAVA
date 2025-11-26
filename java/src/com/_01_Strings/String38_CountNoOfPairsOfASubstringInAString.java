package com._01_Strings;

import java.util.Scanner;

public class String38_CountNoOfPairsOfASubstringInAString {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the main string: ");
        String str = sc.nextLine();
        System.out.print("Enter the substring to search: ");
        String key = sc.nextLine();
        int count = 0;
        int index = 0;
        while ((index = str.indexOf(key, index)) != -1) {
            count++;
            index += key.length(); 
        }
        System.out.println("Main String: " + str);
        System.out.println("Substring: " + key);
        System.out.println("Occurrences: " + count);
        sc.close();
    }
}

//banana
//key = "an"

//output = 2

//aaaaa
//key = "aaa"

//output = 1

//aaaaaa 
//key ="aaa"

//output