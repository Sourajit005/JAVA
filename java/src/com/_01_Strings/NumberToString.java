package com._01_Strings;

public class NumberToString {
	public static void main(String[] args) {
		int n = 845089984;
		
		if(n==0) {
			System.out.println("Zero");
			return;
		}
		
		pw(n/10000000, " Crores "); 
		pw((n/100000)%100 , " Lakhs "); 
		pw((n/1000)%100, " Thousands "); 
		pw((n/100)%10, " Hundreds ");
		
		if (n > 100 && n % 100 != 0) {
            System.out.print("and ");
        }
		
		pw(n % 100, "");
	}
	public static void pw(int n, String s) {
		String[] one = {"", "One", "Two", "Three", "Four", " Five", "Six", "Seven", "Eight", "Nine", "Ten", "Eleven", " Twelve", "Thirteen ", "Forteen", "Fifteen", "Sixteen", " Seventeen ", "Eighteen", "Nineteen"};
		String[] two = {"", "", "Twenty", "Thirty", "Forty", "Fifty", "Sixty", "Seventy", "Eighty", "Ninty"};
		
		if(n == 0) return;
		if(n<20) {
			System.out.print(one[n] + " ");
		}
		else {
			System.out.print(two[n/10] + " " + one[n%10]);
		}
		if(n != 0) {
			System.out.print(s);
		}
	}
}
