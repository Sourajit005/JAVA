package com.FileHandling;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

public class FH02_WriteInAFile {
    public static void main(String[] args) throws IOException {

        // Create a File object that represents the path of the file.
        // If the file does not exist, FileWriter will create it.
        File file = new File("C:\\Users\\HP\\Desktop\\JSP_FH\\B.txt");

        /*
         * FileWriter(file, true)
         * 'true' means append mode.
         * It will NOT overwrite the existing content.
         * It will add new text at the END of the file.
         */
        FileWriter f = new FileWriter(file, true);

        // Check if the file has write permission
        if (file.canWrite()) {

            // Write text into the file. Each write() adds content to the file.
            f.write("I am Sourajit Sahoo\n");
            f.write("I Love Myself.\n");
            f.write("I am in love with JAVA.\n");
            f.write("I am ,\n");

        } else {
            // If file is not writable, show this message
            System.out.println("Can't write... :(");
        }

        // Always close FileWriter to save the changes and release resources.
        f.close();
    }
}
