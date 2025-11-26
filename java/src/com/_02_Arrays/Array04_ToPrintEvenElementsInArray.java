package com._02_Arrays;

public class Array04_ToPrintEvenElementsInArray {
	public static void main(String[] args) {
		int[] a = {6, 5, 2, 0, 8, 5, 6};
		for(int i=0; i<a.length; i++) {
			if(a[i]%2==0) {
				System.out.print(a[i] + " ");
			}
		}
	}
}
