package com._05_DSA.ArrayList;

public class UserProgArrayList {
    public static void main(String[] args) {
        ArrayList a = new ArrayList();

        // Adding elements
        a.add(10);
        a.add(20);
        a.add(30);
        a.add(40);
        a.add(50);
        a.add(60);
        a.add(70);
        a.add(80);
        a.add(90);
        a.add(100);
        a.add(110);

        // Set element at index 1 (example)
        a.set(45, 1);

        // Add at specific index
        a.addIndex(15, 2);

        // Remove an element
        a.remove(4);

        // show all elementd
        a.display();
        
        System.out.println("Size: " + a.size());
        System.out.println("Is Empty " + a.isEmpty());
        System.out.println("Element at index 3: " + a.get(3));
        System.out.println("Contains 70!! " + a.contains(70));
    }
}
