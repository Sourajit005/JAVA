package com._7_DSA.DoubleLinkedList;

public class UserProgDLL {
    public static void main(String[] args) {
        DoubleLinkedList d = new DoubleLinkedList();
        d.add(10);
        d.add(20);
        d.add(30);
        d.add(40);
        d.add(50);
        d.addNodeToFirst(5);
        d.addNodeToLast(55);
        System.out.println("The size is: " + d.size());
        d.display();
        d.revDisplay();
        System.out.println();
        System.out.println("get(5) = " + d.get(5));      // prints 50
        System.out.println("contains(20) = " + d.contains(20)); // true
    }
}
