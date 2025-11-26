package com.Interface;

interface Ii1 {
	void m1(); // Abstract method (Must be implemented)

	default void m2() {
		System.out.println("M2()-I1"); // Default method (Optional to override)
	}
}

class BiB implements Ii1 {
	// 1. Fulfilling the contract (Mandatory)
	@Override
	public void m1() {
		System.out.println("m1 implemented in Class B");
	}

	// 2. Changing the default behavior (Optional)
	@Override
	public void m2() {
		System.out.println("m2 overridden in Class B");
	}
}

public class Test2 {
	public static void main(String[] args) {
		BiB obj = new BiB();
		obj.m1(); // Prints: m1 implemented in Class B
		obj.m2(); // Prints: m2 overridden in Class B
	}
}