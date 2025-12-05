package com.MultiThreading;

class MyThread extends Thread{
	@Override
	public void run() {
		for(int i=1; i<=10; i++) {
			System.out.println("MyThread is Executed :" + i);
		}
	}
}

public class Test {
	public static void main(String[] args) {
		MyThread t1 = new MyThread();//new thread is created
		t1.start();// thread is started
		for(int i=1; i<=10; i++) {
			System.out.println("Main thread is created: " + i);
		}
	}
}
