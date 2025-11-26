package com._14_Exception_Handling;

//public class EH03_NullPointerException {
//	public static void main(String[] args) {
//		String s = "Ayvak";
//		try {
//			System.out.println(s.length()/0);
//		}catch(ArithmeticException e) {
//			System.out.println("Arithmetic-Block");
//		}catch(NullPointerException e) {
//			System.out.println("NullPointerException-Block");
//		}
//	}
//}

public class EH03_NullPointerException {
	public static void main(String[] args) {
		String s = null;//here, in string(null) the double-quotes are not there hence nullPointerException
		try {
			System.out.println(s.length());
		}catch(ArithmeticException e) {
			System.out.println("Arithmetic-Block");
		}catch(NullPointerException e) {
			System.out.println("NullPointerException-Block");
		}
	}
}