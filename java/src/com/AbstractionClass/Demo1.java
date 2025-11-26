package com.AbstractionClass;

abstract class A_A{
	abstract void m1();
	public abstract void m2();
}

abstract class B_B extends A_A{
	@Override
	public void m1() {
		System.out.println("m1()-B_B");
	}
}

class C_C extends B_B{
	@Override
	public void m2() {
		System.out.println("m2()-C_C");
	}
	public void m3() {
		System.out.println("m3()-C_C");
	}
}

public class Demo1 {
	public static void main(String[] args) {
		A_A a = new C_C();
		a.m1();
		a.m2();
		//a.m3();//CTE
		B_B b = new C_C();
		b.m1();
		b.m2();
		//b.m3();//CTE
	}
}
