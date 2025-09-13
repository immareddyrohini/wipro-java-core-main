package com.gl.filemangament;
import java.util.ArrayList;
import java.io.FileWriter;
import java.io.IOException;
import java.io.File;
import java.io.FileReader;

public class File6 {

    public static void main(String[] args) {
        ArrayList<Fruit> fruits = new ArrayList<>();

        fruits.add(new Fruit("apple",10,4));
        fruits.add(new Fruit("banana",20,2));
        fruits.add(new Fruit("orange",15,3));
        fruits.add(new Fruit("grape",25,1));
        fruits.add(new Fruit("kiwi",30,5));

        try {

            File file = new File("FruitStore.txt");
            if(file.exists()){

                System.out.println("File already exists.");

                FileReader reader = new FileReader("FruitStore.txt");
                int charAscii;
                while((charAscii = reader.read()) != -1) {
                    System.out.print((char) charAscii);
                }
                reader.close();

            } else {
                file.createNewFile();
                
                System.out.println("File created successfully.");

                FileWriter writer = new FileWriter(file);
            for (Fruit fruit : fruits) {
                writer.write(fruit.name + " - " + fruit.getTotal() + "\n");
            }
            writer.close();
            
            
            FileReader reader = new FileReader("FruitStore.txt");
                int charAscii;
                while((charAscii = reader.read()) != -1) {
                    System.out.print((char) charAscii);
                }
                reader.close();


            }
            
        } catch (IOException e) {
            System.out.println("An error occurred: " + e.getMessage());
        }

        

    }

}
