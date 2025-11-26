package com.Interface;

interface I11{
	void m1();
	default void m2() {
		System.out.println("M1()-I1");
	}
}
class Bb implements I11{
	@Override
	public void m1() {
		System.out.println("M1()-B");
	}
	@Override
	public void m2() {
		System.out.println("M2()-B");
	}
}
public class Test {
	public static void main(String[] args) {
		I11 i1 = new Bb();
		i1.m1();
		i1.m2();
	}
}
