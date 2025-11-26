package com.AbstractionClass;

abstract class AA {
    abstract void m1();
}

abstract class BB extends AA {
    // BB can remain abstract; no need to implement m1()
}

class CC extends BB {
    @Override
    void m1() {
        System.out.println("m1() - CC");
    }
}

public class Demo {
    public static void main(String[] args) {
        AA a = new CC();
        a.m1();
    }
}
