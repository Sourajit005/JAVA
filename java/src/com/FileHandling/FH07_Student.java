package com.FileHandling;

import java.io.Serializable;

public class FH07_Student implements Serializable{
	
	private static final long serialVersionUID = 1L;
	
	String name;
	int age;
	int id;
	
	public FH07_Student(String name, int age, int id) {
		this.name = name;
		this.age = age;
		this.id = id;
	}
	
	@Override
	public String toString() {
		return "Student [name=" + name + ", age" + age + ", id=" + id + "]";
	}
	
}
