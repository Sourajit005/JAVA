package com.AbstractionClass;

abstract class A{
	abstract public void m1();
	public void m2(){
		System.out.println("m2()-A");
	}
}
class B extends A{
	@Override
	public void m1(){
		System.out.println("m1()-B");
	}
}
public class Test{
	public static void main(String[] args) {
		//A a = new A();//error we cannot create object for abstract class
		B b = new B();
		A a = new B();
		a.m1();//m1()-B
		a.m2();//m2()-A
	}
}
