package com.gl.collections;

import java.util.TreeSet;

public class TreeSetExample {


    public static void main(String[] args) {
        TreeSet<String> names = new TreeSet<>();

        names.add("sai teja");
        names.add(" ");
        names.add(" zain");
        names.add("apple");
        names.add(" banana");
        names.add("apple");

       

        System.out.println("First name in the TreeSet: " + names.first());
        System.out.println("Last name in the TreeSet: " + names.last());
        System.out.println("Names in the TreeSet: " + names);
        System.out.println("Higher than  banana: " + names.higher("banana"));
        System.out.println("Size of TreeSet: " + names.size());
        System.out.println("Descending order of TreeSet: " + names.descendingSet());
     }
    
}
