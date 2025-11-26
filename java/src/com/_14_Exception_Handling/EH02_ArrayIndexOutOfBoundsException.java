package com._14_Exception_Handling;

public class EH02_ArrayIndexOutOfBoundsException {
	public static void main(String[] args) {
		int[] a = {5, 4, 5, 6, 7};
		System.out.println("Main Started");
		try {
			System.out.println(a[6]/0);
		}catch(ArrayIndexOutOfBoundsException | ArithmeticException e) {
			//System.out.println("Handled");
			System.out.println(e.getMessage());//Provides the exception details
			e.printStackTrace();// Provides the lines which are having exceptions
			
		}
		System.out.println("Main Ended");
	}
}

