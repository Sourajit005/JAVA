package com._02_Arrays;

public class Array30_2D_2ndMinElement {
	public static void main(String[] args) {
		int[][] a = {{1,2,3},{4,5,6},{7,8,9}};
		int n = a.length;
		int min = Integer.MAX_VALUE;
		int minS = Integer.MAX_VALUE;
		
		for(int i=0; i<n; i++) {
			for(int j=0; j<n; j++) {
				if(a[i][j]<min) {
					minS = min;
					min = a[i][j];
				}else if(a[i][j]>min && a[i][j]<minS) {
					minS = a[i][j];
				}
			}
		}
		System.out.println(minS);
	}
}
