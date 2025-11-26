package com._01_Strings;

import java.util.Scanner;

public class String09_SortGivenString {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a string: ");
		String str = sc.nextLine();
		char[] arr = str.toCharArray();
		for(int i = 0; i<arr.length-1; i++) {
			for(int j = i + 1; j<arr.length; j++) {
				if(arr[i]>arr[j]) {
					char temp = arr[i];
					arr[i] = arr[j];
					arr[j] = temp;
				}
			}
		}
		String sortedArr = new String(arr);
		System.out.println("Original: " + str);
		System.out.println("Sorted Array is : " + sortedArr);
		sc.close();
	}
}
