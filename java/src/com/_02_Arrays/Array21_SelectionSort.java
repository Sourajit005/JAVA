//Selection Sort - repeatedly finds the smallest element and places it in the correct position, simple but slow for large data.

//🧍‍♂️ “Finding the Shortest Person in a Line”
//Imagine you have a line of people of different heights, and you want to arrange them from shortest to tallest:
//Look at everyone → find the shortest person → move them to the front.
//Now ignore the first person (already sorted).
//From the remaining people, find the next shortest, and move them next.
//Repeat until everyone is ordered.
//Each pass, you select one person to go into the correct position — that’s why it’s called Selection Sort!

/* WAJP to perform SELECTION SORT on an array */

package com._02_Arrays;

import java.util.Arrays;

public class Array21_SelectionSort {
	public static void main(String[] args) {
		int[] a = { 9, 8, 3, 10, 5 };
		int n = a.length;

		for (int i = 0; i < n - 1; i++) {
			int minIndex = i; // assume the first element is the minimum

			// find the index of the smallest element in the remaining array
			for (int j = i + 1; j < n; j++) {
				if (a[j] < a[minIndex]) {
					minIndex = j;
				}
			}

			// swap the found minimum with the element at index i
			int temp = a[i];
			a[i] = a[minIndex];
			a[minIndex] = temp;
		}

		System.out.println(Arrays.toString(a));
	}
}

/*
 WAJP TO DO SELECTION SORT
 
import java.util.Arrays;
public class Array21_SelectionSort{
	public static void main(String[] args) {
		int[] a = {5, 4, 7, 1, 9};
		sort(a);
		System.out.println(Arrays.toString(a));
	}
	public static void sort(int[] a) {
		for(int i=0; i<a.length; i++) {
			int minIndex = i;
			for(int j=i+1; j<a.length; j++) {
				if(a[j]<a[minIndex]) {
					minIndex = j;
				}
			}
			int temp = a[i];
			a[i] = a[minIndex];
			a[minIndex] = temp;
		}
	}
}

 */