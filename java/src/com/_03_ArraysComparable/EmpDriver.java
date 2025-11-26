package com._03_ArraysComparable;

import java.util.Arrays;

public class EmpDriver {
	public static void main(String[] args) {
		Emp e1 = new Emp("Sourajit", 1, 23);
		Emp e2 = new Emp("Nayan", 6, 23);
		Emp e3 = new Emp("Rohit", 5, 25);
		Emp e4 = new Emp("Shiba", 9, 26);
		Emp e5 = new Emp("Sammeq", 20, 21);
		
		Emp e[] = {e1, e2, e3, e4, e5};
		
		Arrays.sort(e);
		for(Emp n : e)
			System.out.println(n);
	}
}
