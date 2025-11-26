package com._04_ArraysComparator;

public class Emp {
	String name;
	int id;
	int age;
	
	public Emp(String name, int id, int age) {
		this.name = name;
		this.id = id;
		this.age = age;
	}
	
	@Override
	public String toString() {
		return "Emp [name=" + name + ", id=" + id + ", age=" + age + "]";
	}
}
