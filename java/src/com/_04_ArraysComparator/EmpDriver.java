package com._04_ArraysComparator;

import java.util.Arrays;
import java.util.Comparator;
import java.util.Scanner;

public class EmpDriver {
	public static Comparator get() {
		Scanner s = new Scanner(System.in);
		System.out.println("1.SortById\n2.SortByAge\n3.SortByNName\n4.None");
		int n = s.nextInt();
		if(n==1) return new SortById();
		else if(n==2) return new SortByAge();
		else if(n==3) return new SortByName();
		else {
			System.out.println("Invalid");
			return null;
		}
	}
	public static void main(String[] args) {
		Scanner s = new Scanner(System.in);
		Emp e1 = new Emp("Ayvak", 0, 26);
		Emp e2 = new Emp("Ram", 2, 29);
		Emp e3 = new Emp("Tara", 1, 24);
		Emp e4 = new Emp("Nithi", 3, 23);
		Emp e5 = new Emp("Ahbus", 4, 21);
		
		Emp[] e = { e1, e2, e3, e4, e5};
		Arrays.sort(e, get());
		for(Emp n : e) {
			System.out.println(n);
		}
	}
}
