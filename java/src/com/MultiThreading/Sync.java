package com.MultiThreading;

class A {
	public synchronized void m1(String s) {
		for(int i=1; i<=10; i++) {
			System.out.println("Executed by: " + s);
		}
	}
}

class MyThread_1 extends Thread{
	A a;
	String s;
	
	public MyThread_1(A a, String s) {
		this.a = a;
		this.s = s;
	}
	public void run() {
		a.m1(s);
	}
}

public class Sync{
	public static void main(String[] args) {
		A a = new A();
		MyThread_1 t1 = new MyThread_1(a, "T1");
		MyThread_1 t2 = new MyThread_1(a, "T2");
		
		t1.start();
		t2.start();
		
	}
}
