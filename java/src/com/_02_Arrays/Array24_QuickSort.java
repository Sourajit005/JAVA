/*

Algorithm			Best 	 Average  Worst	  Space	 Stable	Notes
Bubble Sort			O(n)	 O(n²)	  O(n²)	  O(1)	 ✅ Yes	Simple but inefficient; can be optimized to stop early
Selection Sort		O(n²)	 O(n²)	  O(n²)	  O(1)	 ❌ No	Always scans whole array even if sorted
Insertion Sort		O(n)	 O(n²)	  O(n²)	  O(1)	 ✅ Yes	Fast for small or nearly sorted data
Merge Sort			O(nlogn) O(nlogn) O(nlogn)O(n)	 ✅ Yes	Divide and Conquer; uses extra space
Quick Sort			O(nlogn) O(nlogn) O(n²)   O(logn)❌ No	Fastest in practice; bad pivot → O(n²)
Heap Sort			O(nlogn) O(nlogn) O(nlogn)O(1)	 N❌ No	Based on heap data structure

*/

/*
Quick Sort - Divide and Conquer algorithm that works by choosing a pivot element,
partitioning the array so that all smaller elements go to the left of the pivot and all larger go to the right, then recursively sorting the two sides.
 
1.Choose a pivot element (commonly the last or first element).
2️.Partition the array:
	Move all smaller elements to one side,
	and all larger to the other.
3️. Recursively sort the left and right partitions.
	When recursion finishes, the entire array is sorted.
	
Here in this code it works as providing the middle element as the pivot point.

 */
package com._02_Arrays;

import java.util.Arrays;

public class Array24_QuickSort {
    public static void main(String[] args) {
        int[] a = {4, 5, 3, 2, 1, 0};
        quickSort(a, 0, a.length - 1);
        System.out.println(Arrays.toString(a));
    }
    public static void quickSort(int[] a, int st, int end) {
        if (st >= end) return;
        int i = st;
        int j = end;
        int pivot = a[(st + end) / 2];
        while(i <= j) {
            while (a[i] < pivot) i++;
            while (a[j] > pivot) j--;
            if (i <= j) {
                int temp = a[i];//swapping
                a[i] = a[j];
                a[j] = temp;
                i++;
                j--;
            }
        }
        if (st < j) quickSort(a, st, j);
        if (i < end) quickSort(a, i, end);
    }
}
