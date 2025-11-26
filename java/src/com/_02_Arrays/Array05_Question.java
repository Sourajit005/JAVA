// WAJP to create the array to print 1 to 10 numbers and output sum of even number and odd numbers

package com._02_Arrays;

public class Array05_Question {
	public static void main(String[] args) {
		int[] a = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
		int evenSum = 0, oddSum = 0;
		for(int i=0; i<a.length; i++) {
			if(a[i]%2==0) {
				evenSum += a[i];
			}else {
				oddSum += a[i];
			}
		}
		System.out.println(evenSum);
		System.out.println(oddSum);
	}
}
