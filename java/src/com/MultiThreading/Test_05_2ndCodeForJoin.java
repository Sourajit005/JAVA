package com.MultiThreading;

class Tt_1 extends Thread {
    @Override
    public void run() {
        // Tt_1 should wait until t2 finishes
        try {
            // t2 is a static field in the main class
            Test_05_2ndCodeForJoin.t2.join();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.err.println("Tt_1 interrupted while waiting for Tt_2");
        }

        for (int i = 0; i <= 10; i++) {
            System.out.println("T1: " + i);
            try { Thread.sleep(80); } catch (InterruptedException e) { Thread.currentThread().interrupt(); }
        }
    }
}

class Tt_2 extends Thread {
    @Override
    public void run() {
        // Tt_2 waits until the main thread finishes its job
        try {
            Test_05_2ndCodeForJoin.m.join();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.err.println("Tt_2 interrupted while waiting for main");
        }

        for (int i = 0; i <= 10; i++) {
            System.out.println("T2: " + i);
            try { Thread.sleep(80); } catch (InterruptedException e) { Thread.currentThread().interrupt(); }
        }
    }
}

public class Test_05_2ndCodeForJoin {
    // references that other threads will use
    static Thread m;       // reference to main thread
    static Tt_2 t2;        // reference to the t2 thread

    public static void main(String[] args) {
        // store reference to the current (main) thread
        m = Thread.currentThread();

        // create threads
        Tt_1 t1 = new Tt_1();
        t2 = new Tt_2();

        // start threads
        t1.start();
        t2.start();

        // main does some work (prints), then exits main method
        for (int i = 0; i <= 10; i++) {
            System.out.println("Main : " + i);
            try { Thread.sleep(80); } catch (InterruptedException e) { Thread.currentThread().interrupt(); }
        }

        // when main method ends, the main thread will terminate — allowing t2 (which called m.join()) to continue
    }
}
