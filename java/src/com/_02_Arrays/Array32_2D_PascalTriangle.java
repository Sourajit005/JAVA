/*
								PASCAL TRIANGLE:
								
										1
									1		1
								1		2		1
							1		3		3		1
						1		4		6		4		1
						
Jagged array: 2D array where the columns are not equal to each other.

 */

package com._02_Arrays;

public class Array32_2D_PascalTriangle {
    public static void main(String[] args) {
        int[][] a = new int[5][];
        int n = a.length;
        isPascal(a);
        for (int i = 0; i < n; i++) {
            for (int k = 1; k <= n - i; k++) System.out.print(" ");
            for (int j = 0; j < a[i].length; j++) {
                System.out.print(a[i][j] + " ");
            }
            System.out.println();
        }
    }
    public static void isPascal(int[][] a) {
        int n = a.length;
        for (int i = 0; i < n; i++) {
            a[i] = new int[i + 1];
            for (int j = 0; j < a[i].length; j++) {
                if (j == 0 || j == i)
                    a[i][j] = 1;
                else
                    a[i][j] = a[i - 1][j - 1] + a[i - 1][j];
            }
        }
    }
}

