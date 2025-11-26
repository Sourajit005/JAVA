package com.AbstractionClass;

abstract class ATM {
    abstract void withdraw(int amount);
}

class SBI extends ATM {
    int bal;

    public SBI(int bal) {
        this.bal = bal;
    }

    @Override
    public void withdraw(int amount) {
        if (amount <= bal) {
            bal -= amount;
            System.out.println(amount + " withdrawn successfully");
            System.out.println(bal + " is available balance");
        } else {
            System.out.println("Insufficient Balance");
        }
    }
}

class ICICI extends ATM {
    int bal;

    public ICICI(int bal) {
        this.bal = bal;
    }

    @Override
    public void withdraw(int amount) {
        if (amount <= bal) {
            bal -= amount;
            System.out.println(amount + " withdrawn successfully");
            System.out.println(bal + " is available balance");
        } else {
            System.out.println("Insufficient Balance");
        }
    }
}

class Axis extends ATM {
    int bal;

    public Axis(int bal) {
        this.bal = bal;
    }

    @Override
    public void withdraw(int amount) {
        if (amount <= bal) {
            bal -= amount;
            System.out.println(amount + " withdrawn successfully");
            System.out.println(bal + " is available balance");
        } else {
            System.out.println("Insufficient Balance");
        }
    }
}

public class UserATM {
    public static void main(String[] args) {
        ATM a;

        a = new SBI(2000);
        a.withdraw(2000);
        System.out.println("==============");

        a = new ICICI(1000);
        a.withdraw(1000);
        System.out.println("==============");

        a = new Axis(500);
        a.withdraw(1000);
    }
}
