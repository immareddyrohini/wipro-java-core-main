package com.gl.filemangament;

import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;

public class SerializableExample1 {

    public static void main(String[] args) {
        try{

            Student student = new Student(1, "sai teja", 22);

            FileOutputStream fileOut = new FileOutputStream("student.ser");

            ObjectOutputStream out = new ObjectOutputStream(fileOut);

            out.writeObject(student);
            
            out.close();
            fileOut.close();

            System.out.println("Serialization completed successfully.");
        }
        catch(IOException e){
            System.out.println("An error occurred: " + e.getMessage());
        } 
    }

}
