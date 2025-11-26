/*WAJP to find the sum of diagonals in a single for loop. */
package com._02_Arrays;

public class Array31_2D_SumOfDiagonals {
	public static void main(String[] args) {
		int[][] a = {{1,2,10},{4,5,6},{7,8,9}};
		int n = a.length;
		int sumD = 0;
		int sum1 = 0;
		int sum2 = 0;
		int sumInOneForLoop = 0;
		for(int i=0; i<n; i++) {
			for(int j=0; j<n; j++) {
				if(i==j || i+j==n-1) sumD+=a[i][j];
				if(i==j) sum1 = sum1 + a[i][j];
				if(i+j==n-1) sum2 = sum2 + a[i][j];
			}
		}
		
		for(int i=0; i<n; i++) {
			//1. //for adding when i==j means {0,0} , {1,1}, {2,2}
			sumInOneForLoop += a[i][i];
			//2. //to remove the middle one as it is counted twice
			if(i!=n-1-i) 
				sumInOneForLoop += a[i][n-1-i];//summing it up for the right diagonal
		}
		
		System.out.println(sum1);
		System.out.println(sum2);
		System.out.println(sumD);//for providing sum of both without writing the middle index
		System.out.println("******************************");
		System.out.println(sumInOneForLoop);
	}
}
