package com.MultiThreading;

class Th_1 extends Thread{
	@Override
	public void run() {
		for(int i = 1; i <= 100; i++) {
			try {
				Thread.sleep(100);
			}catch(InterruptedException e) {
				e.printStackTrace();
			}
			System.out.println("Child thread : " + i);
		}
	}
}

public class DaemonThread {
	public static void main(String[] args) throws InterruptedException {
		Th_1 t1 = new Th_1();
		t1.setDaemon(true); // NonDaemon to Daemon
		t1.start();
		
		for(int i = 1; i<=100; i++) {
			Thread.sleep(100);
			System.out.println("Main thread: " + i);
			if(i == 35) 
				System.out.println(10/0);
		}
	}
}
