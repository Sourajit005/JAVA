package com.Interface;


interface I3{
	public static void m1() {
		System.out.println("M1()-I3");
	}
}
class BB implements I3{
	
}
public class Test1 {
	public static void main(String[] args) {
		I3 i3 = new BB();
//		i3.m1();	//m1() is static inside the interface I3.
					//Static methods are not inherited by implementing classes.
		I3.m1();
	}
}
