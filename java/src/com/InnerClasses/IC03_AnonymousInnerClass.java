package com.InnerClasses;

interface I1{
	void m1();
	public default void m2() {
		System.out.println("M2()-I1");
	}
}
public class IC03_AnonymousInnerClass {
	public static void main(String[] args) {
		I1 i1 = new I1() {
			@Override
			public void m1() {
				System.out.println("M1()-Anonymous");
			}
			@Override
			public void m2() {
				System.out.println("M2()-Anonymous");
			}
		};
		i1.m1();
		i1.m2();
	}
}


