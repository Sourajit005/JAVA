package com._02_Arrays;

public class Array01_ForLoop {
	public static void main(String[] args) {
		int[] nums = new int[3];
		nums[0] = 45;
		nums[1] = 49;
		nums[2] = 53;
		//nums[3] = 43; //ArrayIndexOutOfBoundsException
		for(int i=0; i<nums.length; i++) {
			System.out.print(nums[i] + " ");
		}
		System.out.println();
		for(int i=nums.length-1; i>=0; i--) {
			System.out.print(nums[i] + " ");
		}
	}
}
