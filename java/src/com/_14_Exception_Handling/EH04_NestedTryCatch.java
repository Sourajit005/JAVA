package com._14_Exception_Handling;

public class EH04_NestedTryCatch {
	public static void main(String[] args) {
		int[] a = {8, 7,5, 4, 3, 2, 1, 0};
		System.out.println("Main Starts");
		try {
			System.out.println("Outer-Try");
			try {
				System.out.println("Inner-Try");
				System.out.println(a[1] / 0);
			}catch(ArrayIndexOutOfBoundsException e) {
				System.out.println("InnerCatch");
			}
		}catch(ArithmeticException e) {
			System.out.println("Outer-catch");
		}
		System.out.println("Main ends");
	}
}
