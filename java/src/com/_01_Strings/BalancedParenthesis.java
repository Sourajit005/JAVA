package com._01_Strings;

import java.util.Stack;

public class BalancedParenthesis {
	public static void main(String[] args) {
		String s = "({}[])";
		System.out.println(isBalanced(s));
	}
	
	public static boolean isBalanced(String s) {
		Stack<Character> stack = new Stack<Character>();
		for(int i=0; i<s.length(); i++) {
			char ch = s.charAt(i);
			if(ch =='{' || ch=='[' || ch == '(')
				stack.push(ch);
			else if(ch == '}' || ch == ']' || ch == ')') {
				// 1. Check if empty FIRST. If empty, we have a closing bracket with no opening.
				if(stack.isEmpty()) {
					return false;
				}
				// 2. NOW pop.
				char ch1 = stack.pop();
				
				// 3. Check matching. REMOVED the 'stack.isEmpty()' check here because it caused the bug.
				if(!isPair(ch1, ch)) {
					return false;
				}
			}
		}
		return stack.isEmpty();
	}
	
	public static boolean isPair(char ch1, char ch2) {
		return  (ch1 == '(' && ch2 == ')')||
				(ch1 == '{' && ch2 == '}')||
				(ch1 == '[' && ch2 == ']');
	}
}
/*

1. Data_Structure_Implementation. ArrayList, BST, DoubleLinkedList, HashSet, LinkedList
2. Array(sorting, Searching)
3. 2_D Array.
4. String() 42Questions are there. 
5. OOPs, Number, Pattern, Recursion 
6. 1 to 5 any.

Project and all.

Upto Collections he will ask.

Why string is immutable?
	1string object can be referred by any programmers.
	
*/