package com._02_Arrays;

import java.util.Arrays;

public class mcq1 {
	public static void main(String[] args) {
		int[] b = {1,2,3,4};
		m1(b);
		System.out.println(Arrays.toString(b));
	}
	public static void m1(int[] a) {
		a[0]++;
		a[1]++;
	}
}
