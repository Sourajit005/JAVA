/*
Condition						Meaning
a[i][j] > max					Found new largest → update both max and maxS
a[i][j] > maxS && a[i][j] < max	Found new second largest → update only maxS
 * */
package com._02_Arrays;

public class Array29_2D_2ndMaxElement {
	public static void main(String[] args) {
		int max = Integer.MIN_VALUE;
		int maxS = Integer.MIN_VALUE;
		int[][] a = {{1,2,3},{4,5,6},{7,8,9}};
		int n = a.length;
		for(int i=0; i<n; i++) {
			for(int j=0; j<n; j++) {
				if(a[i][j]>max) {
					maxS = max;
					max = a[i][j];
				}else if(a[i][j]>maxS && a[i][j]<max) {
					maxS = a[i][j];
				}
			}
		}
		System.out.println(maxS);
	}
}