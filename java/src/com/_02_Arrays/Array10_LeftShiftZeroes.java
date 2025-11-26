package com._02_Arrays;

public class Array10_LeftShiftZeroes {
	public static void main(String[] args) {
		int[] a = {3,0,2,0,5,0,9};
		int count = 0;
		for(int i=0; i<a.length; i++) {
			if(a[i] == 0) count++;
		}
		
		int[] result = new int[a.length]; // By default, it's full of 0s	                              
		int j = count;
		//Loop through the original array 'a' and copy non-zeroes
		for(int i=0; i<a.length; i++) {
			if(a[i] != 0) {
				result[j] = a[i]; // Place the non-zero number
				j++;              // Move to the next position
			}
		}
		//Print new array
		for(int i=0; i<result.length; i++) {
			System.out.print(result[i] + " ");
		}
		// System.out.println(Arrays.toString(result)); // Prints [0, 0, 0, 3, 2, 5, 9]
	}
}