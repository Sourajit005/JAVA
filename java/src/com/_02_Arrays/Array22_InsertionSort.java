/*
Insertion Sort is a sorting algorithm that builds the final sorted array one element at a time by inserting each element into its correct position among the previously sorted elements.
*/
package com._02_Arrays;

import java.util.Arrays;

public class Array22_InsertionSort {
	public static void main(String[] args) {
		int[] a = {6, 8, 3, 2, 5};
		insertionSort(a);
		System.out.println(Arrays.toString(a));
	}
	public static void insertionSort(int[] a) {
		for(int i=1; i<a.length; i++) {
			int key = a[i];
			int j = i - 1;
			
			while(j>=0 && a[j] > key) {
				a[j+1] = a[j];
				j--;
			}
			a[j+1] = key;
		}
	}
}

//Array unsorted
//hold a element i
//its back as j
//sort them
//then move i forward.
//here all the i's previous elements will be sorted.