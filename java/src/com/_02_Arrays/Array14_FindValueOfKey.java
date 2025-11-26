package com._02_Arrays;

import java.util.Scanner;

public class Array14_FindValueOfKey {
	public static void main(String[] args) {
		int[] a = {9, 3, 5, 7, 6, 2, 3};
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter the number to find: ");
		int key = sc.nextInt();
		boolean found = false;
		for(int i = 0; i < a.length; i++) {
			if(a[i] == key) {
				System.out.println("Found " + key + " at index: " + i);
				found = true;
				break;
			}
		}
		if (found == false) { 
			System.out.println("Key not found" + -1);
		}
		sc.close(); 
	}
}
