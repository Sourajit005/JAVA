package com.Java8;

interface I3{
	int m1(String s);
}
public class J8_LambdaExpressionUsingSTRING {
	public static void main(String[] args) {
		I3 i3 = s -> {return s.length();};
		System.out.println(i3.m1("Sourajit"));
		System.out.println(i3.m1("hello"));
	}
}
