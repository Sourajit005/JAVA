package com.FileHandling;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class FH05_ReadDataUsingBufferReader {
    public static void main(String[] args) throws IOException {

        /*
         * FileReader is used for reading text files (character-based).
         * It reads characters, unlike FileInputStream which reads raw bytes.
         */
        FileReader f = new FileReader("C:\\Users\\HP\\eclipse-workspace\\java\\src\\com\\_8_DSA\\Stack\\Node.java");

        /*
         * BufferedReader improves speed by reading data in larger chunks.
         * It also provides "readLine()" which reads a full line at once.
         */
        BufferedReader bf = new BufferedReader(f);

        /*
         * readLine():
         * → Reads one full line from the file.
         * → Returns the line as a String.
         * → Returns null when the end of the file is reached.
         */
        String s = bf.readLine();

        // Loop until there are no more lines
        while (s != null) {
            System.out.println(s);  // Print the current line
            s = bf.readLine();      // Read next line
        }

        // Close the BufferedReader (which also closes FileReader)
        bf.close();
    }
}


//It will take the number of lines in the code as the number of iterations.