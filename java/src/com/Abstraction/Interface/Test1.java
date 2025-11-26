package com.Abstraction.Interface;

interface I_1 {
    void m1();
}

interface I2 extends I_1 {
    void m2();
}

abstract class B_1 implements I2 {
    @Override
    public void m1() {
        System.out.println("M1() - B");
    }
}

class C extends B_1 {
    @Override
    public void m2() {
        System.out.println("M2() - C");
    }
}

public class Test1 {
    public static void main(String[] args) {
        I_1 I_1 = new C();
        I_1.m1();
        // I_1.m2(); // Not allowed

        I2 i2 = new C();
        i2.m1();
        i2.m2();
    }
}
