package com._02_Arrays;

public class Array06_FindMaxNoInArray {
	public static void main(String[] args) {
		int[] a = {4, 3, 2, 5, 8, 6, 1, 7};
		int max = Integer.MIN_VALUE;
		for(int i=0; i<a.length; i++) {
			if(a[i]>max) {
				max = a[i];
			}
		}
		System.out.println(max);
	}
}
