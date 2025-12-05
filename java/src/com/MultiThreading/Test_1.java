package com.MultiThreading;

class T1 extends Thread{
	@Override
	public void run() {
		for(int i=1; i<=10; i++) {
			System.out.println("T1 is executed: " + i);
		}
	}
}

class T2 extends Thread{
	@Override
	public void run() {
		for(int i = 0; i<=10; i++) {
			System.out.println("T2 is executed: " + i);
		}
	}
}
public class Test_1 {
	public static void main(String[] args) {
		T1 t1 = new T1();
		T2 t2 = new T2();
		t1.setPriority(10);
		t2.setPriority(1);
		t1.start();
		t2.start();
	}
}
