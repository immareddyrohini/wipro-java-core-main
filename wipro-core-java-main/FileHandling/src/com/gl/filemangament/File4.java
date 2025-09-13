package com.gl.filemangament;
import java.io.FileReader;
import java.io.IOException;

public class File4 {

    public static void main(String[] args) {
        try{

            FileReader reader = new FileReader("fruits.txt");
            int charAscii;
            while( (charAscii = reader.read()) != -1) {
                System.out.print((char) charAscii);
            }
            reader.close();
        }
        catch(IOException e){
            System.out.println("An error occurred: " + e.getMessage());
        }
    }

}
