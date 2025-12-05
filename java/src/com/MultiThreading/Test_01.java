package com.MultiThreading;

class Th1 extends Thread{
	
}

public class Test_01 {
	public static void main(String[] args) {
		Thread m = Thread.currentThread();//to get instance of current thread
		System.out.println(m.getName()); // main
		System.out.println(m.getPriority()); // 5
		
		Th1 t = new Th1();
		System.out.println(t.getName());//Thread 0
		System.out.println(t.getPriority());//5
	}
}
