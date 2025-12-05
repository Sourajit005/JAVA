package com.MultiThreading;

public class Test_03_MethodsInThread {
	public static void main(String[] args) throws InterruptedException {
		for(int i=1; i<=100; i++) {
			System.out.println("Main : " + i);
			Thread.sleep(100);
		}
	}
}
