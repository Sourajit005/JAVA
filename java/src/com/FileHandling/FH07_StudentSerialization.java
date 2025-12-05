package com.FileHandling;

import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;

public class FH07_StudentSerialization {
	public static void main(String[] args) throws IOException {
		FH07_Student s1 = new FH07_Student("Rao", 25, 1);
		FileOutputStream f = new FileOutputStream("C:\\Users\\HP\\Desktop\\JSP_FH\\SerializationEg.txt");
		try(ObjectOutputStream o = new ObjectOutputStream(f)){
			o.writeObject(s1);
			System.out.println("Serialization Done");
		}
	}
}
