package com.Java8;

interface I2{
	int sq(int n);
}
public class J8_LambdaExpressionUsingINT {
	public static void main(String[] args) {
		//I2 i2 = i -> {return i * i;};
		I2 i2 = i -> i*i;
		System.out.println(i2.sq(5));
		System.out.println(i2.sq(25));
	}
}
