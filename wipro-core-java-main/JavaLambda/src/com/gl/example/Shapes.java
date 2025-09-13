package com.gl.example;

public class Shapes {

    public static void main(String[] args) {
        GenericsExample<Integer> square = new GenericsExample<>();
        square.setSide(10);
       
        GenericsExample<Double> s2 = new GenericsExample<>();
        s2.setSide(5.5);

        System.out.println(s2.calculateArea());

       //square.setSide(10);
       System.out.println(" S2 side: " + s2.getSide());
    }

}
