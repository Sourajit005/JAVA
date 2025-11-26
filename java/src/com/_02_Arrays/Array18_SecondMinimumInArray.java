/* WAJP to print 2nd minimum element in a given array */
package com._02_Arrays;

public class Array18_SecondMinimumInArray {
	public static void main(String[] args) {
		int[] a = {9, 1, 3, 10, 5, 8};
		int minS = Integer.MAX_VALUE;
		int minF = Integer.MAX_VALUE;
		for(int i=0; i<a.length; i++) {
			if(a[i]<minF) {
				minS = minF;
				minF = a[i];
			}else if(a[i]>minF && a[i]<minS) {
				minS = a[i];
			}
		}
		System.out.println("2nd minimum element: " + minS);
	}
}




