package com.FileHandling;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;

public class FH04_ReadData {
    public static void main(String[] args) throws IOException {

        // Create a File object pointing to the file you want to read.
        File file = new File("C:\\Users\\HP\\eclipse-workspace\\java\\src\\com\\_02_Arrays\\Array22_InsertionSort.java");

        /*
         * FileInputStream is used to read raw bytes from a file.
         * It works for all types of files: text, images, audio, etc.
         * If the file does not exist → FileNotFoundException occurs.
         */
        FileInputStream f = new FileInputStream(file);

        // Check whether the file has read permission
        if (file.canRead()) {

            /*
             * f.read() reads ONE BYTE at a time.
             * It returns:
             *   → byte value (0–255) if data exists
             *   → -1 when the end of the file is reached
             */
            int n = f.read();

            while (n != -1) {

                // Convert byte → char to print readable text
                System.out.print((char) n);

                // Read next byte
                n = f.read();
            }

        } else {
            System.out.println("Cannot read... :(");
        }

        // Always close the stream — very important
        f.close();
    }
}
