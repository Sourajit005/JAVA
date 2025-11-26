package com._14_Exception_Handling;

public class EH06_ExceptionPropagation {
	public static void main(String[] args) {
		System.out.println("Main Starts");
		m1();
		System.out.println("Main Ends");
	}
	public static void m1() {
		System.out.println("M1 started");
		m2();
		System.out.println("M1 ended");
	}
	public static void m2() {
		System.out.println("M2 Started");
		try {
			m3();
		}catch(ArithmeticException e) {
			System.out.println("Handled");
		}
		System.out.println("M2 Ended");
	}
	public static void m3() {
		System.out.println("M3 Started");
		System.out.println(10 / 0);
		System.out.println("M3 Ended");
	}
}
