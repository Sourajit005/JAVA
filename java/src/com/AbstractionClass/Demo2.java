package com.AbstractionClass;

abstract class AAA{
	AAA(){
		System.out.println("AA()-cons");
	}
}

abstract class BBB extends AAA{};

class CCC extends BBB{
	CCC(){
		System.out.println("CC()-cons");
	}
}

public class Demo2 {
	public static void main(String[] args) {
		new CCC();
	}
}
