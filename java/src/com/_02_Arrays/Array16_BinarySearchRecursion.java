package com._02_Arrays;

public class Array16_BinarySearchRecursion {
	public static void main(String[] args) {
		int[] a = {1, 2, 4, 6, 7, 8, 9};
		System.out.println(BSearch(a, 4, 0, a.length-1));
	}
	private static int BSearch(int[] a, int key, int start, int end) {
		if (start > end) {
			return -1;
		}
		int mid = (start + end) / 2;
		if (a[mid] == key) {
			return mid;
		}
		else if (key < a[mid]) {
			return BSearch(a, key, start, mid - 1);
		}
		else { 
			return BSearch(a, key, mid + 1, end);
		}
	}
}
