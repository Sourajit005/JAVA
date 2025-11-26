// WAJP to print the minimum element in array

package com._02_Arrays;

public class Array07_FindMinNoInArray {
	public static void main(String[] args) {
		int[] a = {6, 7, 8, 5, 4, 3, 2};
		int min = a[0]; //let the first value in array is minimum
		for(int i=1; i<a.length; i++) {
			if(a[i]<min) {
				min = a[i];
			}
		}
		System.out.println(min);
	}
}
