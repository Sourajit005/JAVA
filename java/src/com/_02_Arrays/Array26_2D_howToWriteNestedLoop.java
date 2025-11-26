package com._02_Arrays;

//2-D array will store the datas in rows and columns
public class Array26_2D_howToWriteNestedLoop {
	public static void main(String[] args) {
		int[][] a = new int[2][2];
		a[0][0] = 10;
		a[0][1] = 20;
		a[1][0] = 30;
		a[1][1] = 40;
		for(int i=0; i<a.length; i++) {
			for(int j=0; j<a.length; j++) {
				System.out.print(a[i][j] + " ");
			}
			System.out.println();
		}
	}	
}
