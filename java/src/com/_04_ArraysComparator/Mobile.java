package com._04_ArraysComparator;

public class Mobile {
	String name;
	String color;
	int ram;
	int rom;
	
	public Mobile(String name, String color, int ram, int rom) {
		this.name = name;
		this.color = color;
		this.ram = ram;
		this.rom = rom;
	}
	
	@Override
	public String toString() {
		return "Mobile [name =" + name + ", color=" + color + ", ram=" + ram + ", rom=" + rom + "]";  
	}
}
