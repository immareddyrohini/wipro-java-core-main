/*1. Write a class to store cities name and maintain the insertion order and print them? */
package com.gl.collections;

import java.util.LinkedList;

public class City {
    public static void main(String[] args) {
        LinkedList<String> cities = new LinkedList<>();
        cities.add("karimnagar");
        cities.add("hyderabad");
        cities.add("warangal");
        cities.add("adilabad");
        cities.add("tirupati");

        System.out.println("Cities in the order they were added:");
        for (String city : cities) {
            System.out.println(city);
        }
    }

}

    


