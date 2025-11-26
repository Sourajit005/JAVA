package com._02_Arrays;

import java.util.Arrays;

public class comparablemobile implements Comparable{
	String name;
	int ram;
	int rom;
	String color;

	public comparablemobile(String name, int ram, int rom, String color) {
		this.name = name;
		this.ram = ram;
		this.rom = rom;
		this.color = color;
	}
	
	@Override
	public String toString() {
		return "Name= " + name + "|| Ram= " + ram + "|| Rom= " + rom + "|| Color= " + color;
	}
	
	public static void main(String[] args) {
		comparablemobile c1 = new comparablemobile("I Phone", 4, 128, "red");
		comparablemobile c2 = new comparablemobile("Samsung", 8, 456, "Orage");
		comparablemobile c3 = new comparablemobile("Mi",6, 64, "Pink");
		comparablemobile c4 = new comparablemobile("Nokia", 12, 512, "Blue");
		
		comparablemobile arr[] = {c1,c2,c3,c4};
		Arrays.sort(arr);
		
		for(comparablemobile i : arr) {
			System.out.println(i);
		}
	}

	@Override
	public int compareTo(Object o) {
		comparablemobile c = (comparablemobile)o;
		return this.name.compareTo(c.name);
	}
}