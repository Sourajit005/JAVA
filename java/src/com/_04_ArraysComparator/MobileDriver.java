package com._04_ArraysComparator;

import java.util.Arrays;
import java.util.Comparator;
import java.util.Scanner;

public class MobileDriver {
	public static Comparator get(){
		Scanner s = new Scanner(System.in);
		System.out.println("1.SortByName\n2.SortByColor\n3.SortByRam\n4.SortByRom\n5.None");
		int n = s.nextInt();
		if(n==1) return new SortByName();
		else if(n==2) return new SortByColor();
		else if(n==3) return new SortByRam();
		else if(n==4) return new SortByRom();
		else {
			System.out.println("Invalid");
			return null;
		}
	}
	public static void main(String[] args) {
		Scanner s = new Scanner(System.in);
		Mobile m1 = new Mobile("Samsung", "White", 12, 512);
		Mobile m2 = new Mobile("Vivo", "Purple", 8, 256);
		Mobile m3 = new Mobile("Oppo", "Blue", 6, 128);
		Mobile m4 = new Mobile("Redmi", "Orange", 8, 128);
		Mobile m5 = new Mobile("IPhone", "Black", 16, 2048);
		Mobile[] m = {m1, m2, m3, m4, m5};
		Arrays.sort(m, get());
		for(Mobile n : m) {
			System.out.println(n);
		}
	}
}


