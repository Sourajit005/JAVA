package com._02_Arrays;

import java.util.Arrays;

public class Array08_SquareOfIndex {
	public static void main(String[] args) {
		int[] a = {1, 2, 3};
		for(int i=0; i<a.length; i++) {
			a[i] = a[i] * a[i];
			//System.out.print(a[i] + " ");
		}
		System.out.println(Arrays.toString(a));
	}
}
