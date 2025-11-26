package com._06_DSA.LinkedList;
//class Node {
//    Objectele;
//    Node next;
//
//    Node(Objectele) {
//        this.ele = ele;
//        this.next = null;
//    }
//}

public class LinkedListReverse {
    public static Node reverse(Node head) {
        Node prev = null;
        Node curr = head;
        Node next = null;
        while (curr != null) {
            next = curr.next;  // store next
            curr.next = prev;  // reverse the link
            prev = curr;       // move prev forward
            curr = next;       // move curr forward
        }

        return prev; // new head
    }

    public static void printList(Node head) {
        Node temp = head;
        while (temp != null) {
            System.out.print(temp.ele + " ");
            temp = temp.next;
        }
        System.out.println();
    }

    public static void main(String[] args) {
        Node head = new Node(1);
        head.next = new Node(2);
        head.next.next = new Node(3);
        head.next.next.next = new Node(4);
        System.out.print("Original List: ");
        printList(head);

        head = reverse(head);

        System.out.print("Reversed List: ");
        printList(head);
    }
}
