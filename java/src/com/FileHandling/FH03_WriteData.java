package com.FileHandling;

import java.io.FileOutputStream;
import java.io.IOException;

public class FH03_WriteData {
    public static void main(String[] args) throws IOException {

        /*
         * FileOutputStream creates a connection to the file.
         * If the file does not exist → it will be created automatically.
         * If the file exists → it will be OVERWRITTEN (default behavior).
         *
         * To append instead of overwrite, use:
         * new FileOutputStream("path", true);
         */
        FileOutputStream f = new FileOutputStream("C:\\Users\\HP\\Desktop\\JSP_FH\\C.txt");

        String s = "Ayvak";//Text to write into the file

        /*
         * getBytes(): Converts the string into a byte array.
         * FileOutputStream can ONLY write bytes, not strings.
         */
        byte[] b = s.getBytes();

        f.write(b);// Writes the byte array into the file
        
        f.close();// Close the stream to save data and release system resources
    }
}
