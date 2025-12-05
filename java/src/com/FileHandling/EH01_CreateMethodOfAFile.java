package com.FileHandling;

import java.io.File;
import java.io.IOException;

public class EH01_CreateMethodOfAFile {
	public static void main(String[] args) throws IOException {
		File f = new File("C:\\Users\\HP\\Desktop\\JSP_FH");
		//System.out.println(f.mkdir());//Create Folder
		File f1 = new File("C:\\Users\\HP\\Desktop\\JSP_FH\\A.txt");
		//System.out.println(f1.createNewFile());//Create File
		
		System.out.println(f1.canExecute());
		System.out.println(f1.canRead());
		System.out.println(f1.canWrite());

		System.out.println(f1.getAbsolutePath());// Get the path of file
		File f2 = new File("C:\\Users\\HP\\Desktop\\JSP_FH\\B.txt");
		System.out.println(f1.renameTo(f2)); // Rename file 
		System.out.println(f2.getAbsolutePath()); // Get new file path
	}
}
