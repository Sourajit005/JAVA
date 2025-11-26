package com.AbstractionClass;

abstract class Shape {
    String color;

    public Shape(String color) {
        this.color = color;
    }

    abstract public void getArea();
    abstract public void display();
}

class Rectangle extends Shape {
    int length;
    int breadth;

    public Rectangle(String color, int length, int breadth) {
        super(color);
        this.length = length;    
        this.breadth = breadth;  
    }

    @Override
    public void getArea() {
        System.out.println(length * breadth);
    }

    @Override
    public void display() {
        System.out.println(color);
        System.out.println(length);
        System.out.println(breadth);
    }
}

class Circle extends Shape {
    int r;

    public Circle(String color, int r) {
        super(color);
        this.r = r; 
    }

    @Override
    public void getArea() {
        double res = 3.14 * r * r;
        System.out.println(res);
    }

    @Override
    public void display() {
        System.out.println(color);
        System.out.println(r);
    }
}

public class Demo3 {
    public static void main(String[] args) {
        Shape s;

        s = new Rectangle("Red", 10, 15);
        s.getArea();
        s.display();

        System.out.println("-------------------------------");

        s = new Circle("White", 20);
        s.getArea();
        s.display();
    }
}
