package com.gl.collections;

import java.util.HashSet;

public class HashSetWorking {

    public static void main(String[] args) {
        HashSet<String> names = new HashSet<>();

        names.add("Jack");
        names.add("Jack");
        names.add("King");
        names.add("Queen");
        names.add("king");
        names.add("queen");
        names.add(null);

        System.out.println("Names in the HashSet: " + names);
        System.out.println("Size of HashSet: " + names.size());
    }

}
