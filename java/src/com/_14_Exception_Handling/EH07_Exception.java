package com._14_Exception_Handling;

public class EH07_Exception {
	public static void main(String[] args) {
		int[] a = {1, 2, 3};
		String s = null;
		try {
			System.out.println(s.length());
		}catch(ArithmeticException e) {
			System.out.println("Arithmetic-Block");
		}catch(ArrayIndexOutOfBoundsException e) {
			System.out.println("ArrayIndex-Block");
		}catch(Exception e) {
			System.out.println("Exception-Block");
		}
//		catch(NullPointerException e) {
//			System.out.println("NullPointerException-Block");
//		}
		//Unreachable catch block for NullPointerException.
		//It is already handled by the catch block for exception.
	}
}
