package com._02_Arrays;

public class Array27_2D_howToWriteJaggedArray {
	public static void main(String[] args) {
		int[][] a = new int[3][];
		a[0] = new int[2];
		a[1] = new int[1];
		a[2] = new int[3];
		for(int[] i : a) {
			for(int j : i) {
				System.out.print(j + " ");
			}
			System.out.println();
		}
		System.out.println();
		System.out.println();
		System.out.print("\\-----------****------*****---------//");
		System.out.println();
		System.out.println();
		for(int i=0; i<a.length; i++) {
			for(int j=0; j<a[i].length; j++) {
				System.out.print(a[i][j] + " ");
			}
			System.out.println();
		}
	}
}
