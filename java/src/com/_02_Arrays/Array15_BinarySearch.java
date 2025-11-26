package com._02_Arrays;

public class Array15_BinarySearch {
	public static void main(String[] args) {
		int[] a = {2, 3, 4, 6, 8, 9};
		System.out.println(BSearch(a, 6));
	}
	public static int BSearch(int[] a, int key) {
		int st=0;
		int end = a.length-1;
		while(st<=end) {
			int mid = (st + end)/2;
			if(key == a[mid])
				return mid;
			else if(key<a[mid]) {
				end = mid - 1;
			}
			else
				st = mid + 1;
		}
		return -1;
	}
}
