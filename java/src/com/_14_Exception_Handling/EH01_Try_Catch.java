package com._14_Exception_Handling;

public class EH01_Try_Catch {
	public static void main(String[] args) {
		System.out.println("Main Starts");
		try {
			System.out.println(10 / 0);
		}catch(ArithmeticException e) {
			System.out.println("Handled");
		}
		System.out.println("Main Ends");
	}
}

/*

try{
 	// we need to give a problem. If it doesnot work then go to CATCH
}catch(){
	// here we need to share the alternate-solution.
}

*/