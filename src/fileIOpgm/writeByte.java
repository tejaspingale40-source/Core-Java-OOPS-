package fileIOpgm;

import java.io.*;
import java.io.IOException;

public class writeByte {
    public static void main(String[] args) throws IOException {

        FileOutputStream fos = new FileOutputStream("byte.txt");
        String text="hello Teja";

        fos.write(text.getBytes());
        fos.close();
        System.out.println("Data written successfully");

    }
}
