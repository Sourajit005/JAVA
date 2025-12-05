package com.MultiThreading;

public class Bank {
	int bal;
	
	public Bank(int bal) {
		this.bal = bal;
	}
	
	public synchronized void Withdraw(int amount) {
		if(amount > bal) {
			System.out.println("Less bal...");
			try {
				wait();
			}catch(InterruptedException e) {
				
			}
		}
		bal -= amount;
		System.out.println(amount + " withdraw done");
		System.out.println(bal + " available bal");
	}
	public synchronized void deposit(int amount) {
		System.out.println("Going to deposit...");
		bal += amount;
		notify();
		System.out.println("Deposit Done");
	}
	
	public static void main(String[] args) {
		Bank b = new Bank(500);
		new Thread() {
			public void run() {
				b.Withdraw(1000);
			}
		}.start();
		new Thread() {
			public void run() {
				b.deposit(1000);
			}
		}.start();
	}
}
