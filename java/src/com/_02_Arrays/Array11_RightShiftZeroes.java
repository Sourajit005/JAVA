package com._02_Arrays;

import java.util.Arrays; 

public class Array11_RightShiftZeroes {
	public static void main(String[] args) {
		int[] a = {3,0,2,0,5,0,7};
		int[] result = new int[a.length];// It starts as [0, 0, 0, 0, 0, 0, 0]
		int j = 0;// beginning of index
		for(int i = 0; i < a.length; i++) {
			if(a[i] != 0) {
				result[j] = a[i]; // Place the non-zero number
				j++;              // Move the write index forward
			}
		}
		System.out.println(Arrays.toString(result));
	}
}