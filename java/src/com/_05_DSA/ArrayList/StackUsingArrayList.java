package com._05_DSA.ArrayList;

import java.util.ArrayList;

public class StackUsingArrayList<T> {

    // Internal data structure
    private ArrayList<T> list;

    public StackUsingArrayList() {
        this.list = new ArrayList<>();
    }

    /**
     * PUSH: Adds an element to the top of the stack.
     * Time Complexity: O(1)
     */
    public void push(T data) {
        list.add(data);
    }

    /**
     * POP: Removes and returns the top element.
     * Time Complexity: O(1)
     */
    public T pop() {
        if (isEmpty()) {
            System.out.println("Stack is empty.");
            return null;
        }
        // Remove the last element in the list
        return list.remove(list.size() - 1);
    }

    /**
     * PEEK: Returns the top element without removing it.
     * Time Complexity: O(1)
     */
    public T peek() {
        if (isEmpty()) {
            System.out.println("Stack is empty.");
            return null;
        }
        // Get the last element in the list
        return list.get(list.size() - 1);
    }

    /**
     * Helper: Checks if stack is empty.
     */
    public boolean isEmpty() {
        return list.isEmpty();
    }
    
    /**
     * Helper: Returns current size.
     */
    public int size() {
        return list.size();
    }

    // --- Main Method for Testing ---
    public static void main(String[] args) {
        StackUsingArrayList<Integer> stk = new StackUsingArrayList<>();

        // 1. Push elements
        stk.push(10);
        stk.push(20);
        stk.push(30);
        stk.push(40);

        System.out.println("Top element is: " + stk.peek()); // Should be 40

        // 2. Pop elements
        System.out.println("Popped: " + stk.pop()); // Removes 40
        System.out.println("Popped: " + stk.pop()); // Removes 30

        System.out.println("New Top element is: " + stk.peek()); // Should be 20
        
        // 3. Check Empty
        System.out.println("Is empty? " + stk.isEmpty()); // false
    }
}