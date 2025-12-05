package com.Java8;

@FunctionalInterface
interface I1{
	void m1(int i, int j);
}
public class J8_LambdaExpression {
	public static void main(String[] args) {
		I1 i1 = (i, j) -> System.out.println("M1 is Executed: " + i + ", " + j);
		i1.m1(10, 20);
		i1.m1(10, 30);
	}
}
