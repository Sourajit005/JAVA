// A matrix is a hankle matrix if the elements along every anti-diagonal is same.

package com._02_Arrays;

import java.util.Scanner;
public class Hankel_Matrix {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		int m = sc.nextInt();
		
		int[][] A = new int[n][m];
		for(int i = 0; i < n; i++) {
			for(int j = 0; j < m; j++) {
				A[i][j] = sc.nextInt();
			}
		}
		System.out.println(isHankel(A));
		sc.close();
	}

	public static boolean isHankel(int [][] A) {
		int n = A.length;
		int m = A[0].length;
		
		//check all anti-diagonals starting from the top row
		for(int startCol = 0; startCol < m; startCol++) {
			int val = A[0][startCol];
			int r = 0, c = startCol;
			
			while(r < n && c >= 0) {
				if(A[r][c] != val)
					return false;
				r++;
				c--;
			}
		}
		//check all anti-diagonals starting from the rightmost column
		for(int startRow = 1; startRow < n; startRow++) {
			int val = A[startRow][m - 1];
			int r = startRow, c = m - 1;
			
			while(r < n && c >=0) {
				if(A[r][c] != val) 
					return false;
				r++;
				c--;
			}
		}
		return true;
	}
}
