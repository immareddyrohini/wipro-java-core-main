package com.gl.filemangament;
import java.io.IOException;
import java.io.FileWriter;
import java.io.File;
import java.io.FileReader;

public class File5 {

    public static void main(String[] args) {

    try{

        File file = new File("mult.txt");
        if(file.exists()){

            System.out.println("File already exists.");
            System.out.println("Multiplication table written to file.");

            FileReader reader = new FileReader("mult.txt");
            int charAscii;
            while((charAscii = reader.read()) != -1){
                System.out.print((char)charAscii);
            }
            reader.close();

        }
        else{
            file.createNewFile();
            FileWriter writer = new FileWriter("mult.txt");
           
            for(int i=1; i<=10; i++){
                writer.write( i + " * 3 = " + (i * 3) + "\n");
                
            }
             writer.close();

            FileReader reader = new FileReader("mult.txt");
            int charAscii;
            while((charAscii = reader.read()) != -1){
                System.out.print((char)charAscii);
            }
            reader.close();
        }
    }
    catch(IOException e){
        System.out.println("An error occurred: " + e.getMessage());
    }
    

}
}
