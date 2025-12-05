package com.FileHandling;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class FH05_ReadDataUsingBufferReaderCntWords {
    public static void main(String[] args) throws IOException {

        // FileReader is used to read characters from a text file
        FileReader f = new FileReader("C:\\Users\\HP\\Desktop\\JSP_FH\\Random.txt");

        /*
         * BufferedReader wraps FileReader to improve performance.
         * It reads large chunks of data at once and provides readLine() method.
         */
        BufferedReader bf = new BufferedReader(f);

        // Read the first line of the file
        String s = bf.readLine();

        // To store the entire file content in one string
        String res = "";

        // Loop until all lines are read (readLine returns null at EOF)
        while (s != null) {
            res += s + " ";   // Add the line to result string (with a space for word separation)
            s = bf.readLine(); // Read next line
        }

        // Split the full content into words using space as delimiter
        String[] str = res.trim().split(" ");

        // Print how many words were found
        System.out.println(str.length);

        // Close the BufferedReader (also closes the FileReader)
        bf.close();
    }
}

//1. Faster Reading (Major Benefit)
//		BufferedReader reads big chunks of data at once into a buffer (like 8KB), instead of reading one character at a 		time like FileReader.
//		This reduces:
//			File access calls, Disk IO operations
//			⭐ Result → The program becomes much faster, especially for large files.

//2. Supports readLine()
//		FileReader cannot read an entire line.BufferedReader gives a convenient method:
//		String line = bf.readLine();
//		This allows:
//			Reading line by line, Processing text easily
//			Word counting / pattern matching / parsing, Your program cannot work without this method.

//3. More Memory Efficient for Large Files
//		Instead of storing the whole file in memory at once, you read one line at a time.
//		This helps when:
//			File is huge, System memory is limited

//4. Recommended for Text Processing
//		BufferedReader is ideal when you need to:
//		Count words, Count lines, Process text, Read config files, Read code files, Handle logs
//		It’s the most commonly used class for reading text files in Java.