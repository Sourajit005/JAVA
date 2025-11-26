//Arrays.deepToString() is used to print multi-dimensional arrays properly, showing the full structure instead of memory addresses.

package com._02_Arrays;

import java.util.Arrays;

public class Array28_2D_DeepToString {
	public static void main(String[] args) {
		int[][] a = {{1,2,3},
					 {4,5,6},
					 {7,8,9}};
		int n = a.length;
		System.out.println(Arrays.deepToString(a));
		System.out.println("............................................");
		for(int[]b : a) {
			for(int m : b) {
				System.out.print(m + " ");
			}
			System.out.println();
		}
		System.out.println("*********************************************");
		for(int[]b : a) System.out.println(Arrays.toString(b));
		System.out.println("#############################################");
		int max = 0;
		for(int i = 0; i<n; i++) {
			for(int j=0; j<n; j++) {
				if(a[i][j]>max) max = a[i][j];
			}
		}
		System.out.println(max);
	}
}
