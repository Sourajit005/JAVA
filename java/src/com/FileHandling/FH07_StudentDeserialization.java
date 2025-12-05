package com.FileHandling;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.ObjectInputStream;

public class FH07_StudentDeserialization {
	public static void main(String[] args) throws IOException, ClassNotFoundException {
	    FileInputStream f = new FileInputStream("C:\\Users\\HP\\Desktop\\JSP_FH\\SerializationEg.txt");
	    try (ObjectInputStream o = new ObjectInputStream(f)) {
	        FH07_Student s = (FH07_Student) o.readObject();
	        System.out.println(s);
	    }
	}

}
