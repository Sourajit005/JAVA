package com._02_Arrays;

public class Array35_2D_TransposeOfMatrix {
	public static void main(String[] args) {
		int[][]a = {{1,2,3},{4,5,6},{7,8,9}};
		int[][]b = new int[a.length][a.length];
		//calculation of transpose
		for(int i=0; i<a.length; i++) {
			for(int j=0; j<b.length; j++) {
				b[j][i] = a[i][j];
			}
		}
		//printing the original matrix
		System.out.println("Original Matrix:");
        for (int i = 0; i < a.length; i++) {
            for (int j = 0; j < a[i].length; j++) {
                System.out.print(a[i][j] + " ");
            }
            System.out.println();
        }
		
        //printing the transposed matrix
		System.out.println("\nTransposed Matrix: ");
		for(int i=0; i<b.length; i++) {
			for(int j=0; j<b[i].length; j++) {
				System.out.print(b[i][j] + " ");
			}
			System.out.println();
		}
	}
}
