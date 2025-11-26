package com.Encapsulation;

import java.util.Scanner;

public class MobileDriver {
	public static void main(String[] args) {
		Scanner s = new Scanner(System.in);
		boolean r = true;
		Mobile m = null;
		do {
			System.out.println("1.Add\n2.Fetch Price\n3.Display\n4.Change Color\n5.Exit");
			int n = s.nextInt();
			switch (n) {
			case 1: {
				System.out.println("Enter mobile details:");
				String name = s.next();
				int ram = s.nextInt();
				int rom = s.nextInt();
				double price = s.nextDouble();
				String color = s.next();
				m = new Mobile(name, ram, rom, price, color);
			}
				break;

			case 2:{
				if(m!=null) System.out.println(m.getPrice());
				else
					System.out.println("mobile not added");
			}break;
			case 3:{
				if(m!=null) System.out.println(m.getPrice());
				else System.out.println("mobile not added");
			}break;
			case 4:{
				if(m!=null) { System.out.println(m.getPrice());
				System.out.println("Enter new color:");
				String newColor = s.next();
				System.out.println("Old color:" + m.getColor());
				m.setColor(newColor);
				System.out.println("New color:" + m.getColor());
			}else System.out.println("Mobile not added");
			}break;
			case 5:{
				r = false;
				System.out.println("Thank you visit again");
			}break;
			}
		} while (r);
		s.close();
	}
}
