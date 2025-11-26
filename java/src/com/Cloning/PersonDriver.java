package com.Cloning;

public class PersonDriver{
	public static void main(String[] args) throws CloneNotSupportedException{
	    Person p1 = new Person("Sourajit", 22, new Address("Bangalore", "India"));
	    Person p2 = (Person)p1.clone();
	    p2.address.city="Odisha";
	    System.out.println(p1);
	    System.out.println(p2);
	}
}