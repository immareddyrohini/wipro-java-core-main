package com.gl.example;
// This is the Fruit class with an inner class seed
// The inner class seed has its own properties and methods
public class Fruit {

    String name;
    String color;

    class seed{
        String color;
        int count;

        public void printSeedDetails() {
            System.out.println("Seed Color: " + color);
            System.out.println("Seed Count: " + count);
        }
    }

}
