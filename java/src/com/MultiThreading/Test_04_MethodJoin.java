package com.MultiThreading;

class Tt1 extends Thread {
	public void run() {
		try {
			Test_04_MethodJoin.m.join();
		}catch(InterruptedException e) {
			
		}
		for(int i = 0 ; i<=10; i++) {
			System.out.println("T1: " + i);
		}
	}
}

class Tt2 extends Thread {
	public void run() {
		for(int i = 0 ; i<=10; i++) {
			System.out.println("T2: " + i);
		}
	}
}

public class Test_04_MethodJoin {
	static Thread m;
	public static void main(String[] args) throws InterruptedException {
		m = Thread.currentThread();
		Tt1 t1 = new Tt1();
		Tt2 t2 = new Tt2();
		t1.start();
		t2.start();
		t2.join();
		for(int i = 1; i<=10; i++) {
			System.out.println("Main : " + i);
		}
	}
}


//t1 = t3.join();
//t2 = 
//t3(MAIN) = t2.join();
