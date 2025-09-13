package com.gl.filemangament;
import java.io.FileWriter;
import java.io.IOException;
import java.io.File;
import java.util.ArrayList;


public class File3 {
public static void main(String[] args) {

    ArrayList<String> fruits = new ArrayList<>();

    fruits.add("mango");
    fruits.add("banana");
    fruits.add("apple");
    fruits.add("orange");
    fruits.add("grapes");


    try{
        File file = new File("fruits.txt");
        if(file.exists()){
            System.out.println("File already exists.");
            for(String fruit : fruits) {
                System.out.println(fruit);
                FileWriter writer = new FileWriter("fruits.txt", true);
                writer.write(fruit + "\n");
                writer.close();
            }
          

        } else {
            file.createNewFile();
            System.out.println("File created successfully.");

            FileWriter writer = new FileWriter("fruits.txt");
            for(String fruit : fruits) {
                writer.write(fruit + "\n");
            }
            writer.close();
        }


    }
    catch(IOException e){
        System.out.println("An error occurred: " + e.getMessage());
    }
    catch(ArrayIndexOutOfBoundsException e){
        System.out.println("Array index is out of bounds: " + e.getMessage());
    }
}
}
