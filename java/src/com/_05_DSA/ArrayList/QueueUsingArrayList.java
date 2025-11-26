/* IMPLEMENT QUEUE USING ARRAY LIST */

package com._05_DSA.ArrayList;

import java.util.ArrayList;

public class QueueUsingArrayList<T> {
    // The internal data structure
    private ArrayList<Object> list;
    // Constructor
    public QueueUsingArrayList() {
        this.list = new ArrayList<>();
    }

    /**
     * Enqueue: Adds an element to the end of the queue.
     * Time Complexity: O(1) (Amortized)
     */
    public void add(Object data) {
        list.add(data);
    }

    /**
     * Dequeue: Removes and returns the element from the front.
     * Time Complexity: O(N) - Because all subsequent elements must shift.
     */
    public Object remove() {
        if (isEmpty()) {
            System.out.println("Queue is empty. Cannot remove.");
            return null;
        }
        // remove(0) removes the element at the first index
        return list.remove(0);
    }

    /**
     * Peek: Returns the front element without removing it.
     * Time Complexity: O(1)
     */
    public Object peek() {
        if (isEmpty()) {
            System.out.println("Queue is empty.");
            return null;
        }
        return list.get(0);
    }

    /**
     * Helper: Checks if the queue is empty.
     */
    public boolean isEmpty() {
        return list.isEmpty();
    }

    /**
     * Helper: Returns current size of the queue.
     */
    public int size() {
        return list.size();
    }

    public static void main(String[] args) {
        // Create a Queue of Integers
        QueueUsingArrayList<Integer> q = new QueueUsingArrayList<>();

        // 1. Enqueue elements
        q.add(10);
        q.add(20);
        q.add(30);
        q.add(40);

        System.out.println("Front element is: " + q.peek()); // Should be 10

        // 2. Dequeue elements
        System.out.println("Removed: " + q.remove()); // Removes 10
        System.out.println("Removed: " + q.remove()); // Removes 20

        System.out.println("New Front element is: " + q.peek()); // Should be 30
        
        // 3. Check size
        System.out.println("Current Size: " + q.size()); // Should be 2
    }
}