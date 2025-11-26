package com._03_ArraysComparable;

public class Mobile implements Comparable <Mobile>{
	String name;
	int ram;
	int rom;
	String color;
	
	public Mobile(String name, int ram, int rom, String color) {
		this.name = name;
		this.ram = ram;
		this.rom = rom;
		this.color = color;
	}
	
	public String toString() {
		return "[name=" + name + ", ram=" + ram + ", rom" + rom + ", color=" + color + "]";
	}
	
	public int compareTo(Mobile m) {
		return this.color.compareTo(m.color);
	}
	
}
