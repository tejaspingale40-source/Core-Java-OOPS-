package fileIOpgm;

import java.io.*;

public class Readbyte {
    public static void main(String[] args) throws IOException {

        FileInputStream fis =new FileInputStream("byte.txt");
        System.out.println(new java.io.File("byte.txt").getAbsolutePath());

        int i;
        while ((i= fis.read()) !=-1);
        {
            System.out.println((char) i);
        }

        fis.close();


    }
}
