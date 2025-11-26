package com._14_Exception_Handling;

import java.io.FileNotFoundException;
import java.io.FileReader;

public class EH05_UncheckedCheckedException {
	public static void main(String[] args) {
		System.out.println("Main Starts");
		try {
			FileReader f = new FileReader("D:\\java\\F.java");
			System.out.println("Reading Data");
		}catch(FileNotFoundException e) {
			System.out.println("Handled");
		}
		System.out.println("Main Ends");
	}
}
