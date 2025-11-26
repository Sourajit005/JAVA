package com.Encapsulation;

public class Mobile {
    // Private data members (Encapsulation)
    private String name;
    private int ram;
    private int rom;
    private double price;
    private String color;

    // Parameterized constructor
    public Mobile(String name, int ram, int rom, double price, String color) {
        this.name = name;
        this.ram = ram;
        this.rom = rom;
        this.price = price;
        this.color = color;
    }

    // Getter methods
    public String getName() {
        return name;
    }

    public int getRam() {
        return ram;
    }

    public int getRom() {
        return rom;
    }

    public double getPrice() {
        return price;
    }

    public String getColor() {
        return color;
    }

    // Setter method for color (as per driver code)
    public void setColor(String color) {
        this.color = color;
    }

    // Display method to print all details
    public void display() {
        System.out.println("Mobile Details:");
        System.out.println("Name: " + name);
        System.out.println("RAM: " + ram + "GB");
        System.out.println("ROM: " + rom + "GB");
        System.out.println("Price: ₹" + price);
        System.out.println("Color: " + color);
    }
}
