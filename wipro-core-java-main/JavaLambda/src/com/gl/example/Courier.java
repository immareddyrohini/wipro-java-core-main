package com.gl.example;

public class Courier {

    public static void main(String[] args) {
        Package<Double, Integer, Double> package1 = new Package<>(10.5, 5, 2.0);


        System.out.println("Volume of package1: " + package1.calculateVolume());

     

        
    }

}
