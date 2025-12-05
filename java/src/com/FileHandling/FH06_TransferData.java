package com.FileHandling;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class FH06_TransferData {
    public static void main(String[] args) throws IOException {

        /*
         * FileReader:
         * Used to read characters from an existing text file.
         * Here, we are reading the contents of Node.java.
         */
        FileReader f = new FileReader(
            "C:\\Users\\HP\\eclipse-workspace\\java\\src\\com\\_8_DSA\\Stack\\Node.java"
        );

        /*
         * FileWriter:
         * Used to write characters into another file.
         * If the file does not exist → it is created automatically.
         * If it exists → content will be overwritten (default behavior).
         */
        FileWriter fw = new FileWriter(
            "C:\\Users\\HP\\Desktop\\JSP_FH\\FileTransfer.txt"
        );

        /*
         * BufferedReader:
         * Wraps FileReader to improve performance and
         * provides the readLine() method which reads an entire line at once.
         */
        BufferedReader bf = new BufferedReader(f);

        // Read the first line of the input file
        String s = bf.readLine();

        /*
         * Loop through the file until readLine() returns null,
         * which means we have reached the end of the file.
         */
        while (s != null) {

            // Write the current line into the new file
            fw.write(s + "\n");  // Adding newline for proper formatting

            // Read the next line
            s = bf.readLine();
        }

        // Close the FileWriter to save changes and release system resources
        fw.close();

        // Close BufferedReader (also closes FileReader internally)
        bf.close();
    }
}
