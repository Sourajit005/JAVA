/* WAJP to print the sum of odd indexed values. */
package com._02_Arrays;

public class Array12_SumOfOddIndexValues {
	public static void main(String[] args) {
		int[]a = {7,3,6,8,5,2};
		int sum = 0;
		for(int i=1; i<a.length; i+=2) {
			sum += a[i];
		}
		System.out.println(sum);
	}
}
