/* WAJP to print 2nd maxmimum element in a given array */

package com._02_Arrays;

public class Array17_SecondMaximumInArray {
	public static void main(String[] args) {
		int[] a = {9, 1, 3, 10, 5, 8};
		int maxS = Integer.MIN_VALUE;
		int maxF = Integer.MIN_VALUE;
		for(int i=0; i<a.length; i++) {
			if(a[i]>maxF) {
				maxS = maxF;
				maxF = a[i];
			}else if(a[i]>maxS && a[i]<maxF) {
				maxS = a[i];
			}
		}
		System.out.println("2nd highest element: " + maxS);
	}
}
