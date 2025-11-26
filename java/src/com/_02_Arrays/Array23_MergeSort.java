/*
Merge Sort is a divide-and-conquer algorithm that divides the array into smaller subarrays, sorts them individually, and then merges them back together in sorted order.
 */
package com._02_Arrays;

import java.util.Arrays;

public class Array23_MergeSort {
	public static void main(String[] args) {
		int[] a = {9,1,3,5,2};
		sort(a);
		System.out.println(Arrays.toString(a));
	}
	public static void sort(int[] a) {
		if(a.length<=1) return;
		int[] left = new int[a.length/2];//first half
		int[] right = new int[a.length-left.length];//second half
		//copy elements into left and right
		for(int i=0; i<left.length; i++) 
			left[i] = a[i];
		for(int j=0; j<right.length; j++) 
			right[j] = a[left.length+j];
		sort(left);
		sort(right);
		mergeSort(left, right, a);
	}
	public static void mergeSort(int[]a, int[]b, int[]c) {//a=leftSortedArr, b=rightSortedArr, c=finalArrayToHoldMergeArray
		int i=0, j=0, k=0;
		//Picks the smaller element from a[i] or b[j] and copies it into c[k].
		//Keeps doing this until one array is exhausted.
		while(i<a.length && j<b.length) {
			if(a[i]<b[j]) 
				c[k++] = a[i++];
			else 
				c[k++] = b[j++];
		}
		//copy remaining elements, if any.
		while(i<a.length) 
			c[k++] = a[i++];
		while(j<b.length) 
			c[k++] = b[j++];
	}
}
