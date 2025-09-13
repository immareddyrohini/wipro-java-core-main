package com.gl.example;

public class Shop {

    public static void main(String[] args) {
        Fruit apple = new Fruit();
        apple.name = "Apple";
        apple.color = "Red";

        Fruit.seed appleseed = apple.new seed();
        appleseed.color = "Brown";
        appleseed.count = 5;
        appleseed.printSeedDetails();
    }

}
