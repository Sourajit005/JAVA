//Member Inner Class (Non-static inner class)

package com.InnerClasses;

public class IC02_InnerClass {
	final int i = 10;
	private static int j = 20;
	
	class D{
		public void m1() {
			System.out.println(i);
			System.out.println(j);
		}
	}
	
	public static void main(String[] args) {
		IC02_InnerClass c = new IC02_InnerClass();
		D d = c.new D();
		d.m1();
	}
}
