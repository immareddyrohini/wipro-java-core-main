package com.gl.filemangament;

import java.io.FileInputStream;
import java.io.ObjectInputStream;

public class DeserializationExample1  {

    public static void main(String[] args) {
        try{

            FileInputStream fin = new FileInputStream("student.ser");

            ObjectInputStream obj = new ObjectInputStream(fin);

            Student student = (Student)obj.readObject();

            System.out.println("student id: " + student.id + " name: " + student.name + " age: " + student.age);

            
        }
        catch(Exception e){
            System.out.println("An error occurred: " + e.getMessage());
        } 
    }

}
