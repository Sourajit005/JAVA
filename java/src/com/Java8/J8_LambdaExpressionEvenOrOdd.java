package com.Java8;

// Functional Interface (only ONE abstract method allowed for lambda)
interface I4 {
    boolean isEven(int i);   // Method to check if a number is even
}

public class J8_LambdaExpressionEvenOrOdd {
    public static void main(String[] args) {
 
        // "Take input i, return true if i is divisible by 2, otherwise false"
        I4 i4 = i -> i % 2 == 0;
        
        // Calling the isEven() method using lambda implementation
        System.out.println(i4.isEven(45));  // false → 45 is not even
        System.out.println(i4.isEven(22));  // true → 22 is even
    }
}
