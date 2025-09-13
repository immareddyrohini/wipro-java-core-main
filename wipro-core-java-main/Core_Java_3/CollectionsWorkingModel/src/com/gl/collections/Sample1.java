package com.gl.collections;

import java.util.List;
import java.util.ArrayList;

public class Sample1 {

public static void main(String[] args) {
     List<Integer> list = new ArrayList<>();
     System.out.println("Is the list empty? " + list.isEmpty());

    list.add(5);
    list.add(6);
    list.add(7);
    list.add(6);

    list.add(10);
    System.out.println("List before modification: " + list);

    list.set(0,15);
    System.out.println("List after modification: " + list);

    list.remove(0);
    System.out.println("List after removal: " + list);

    list.get(0);
    System.out.println("First element in the list: " + list.get(0));

    list.size();
    System.out.println("Size of the list: " + list.size());

    list.indexOf(15);
    System.out.println("Index of element 15: " + list.indexOf(15));

    list.lastIndexOf(7);
    System.out.println("Last index of element 7: " + list.lastIndexOf(7));

    list.contains(5);
    System.out.println("Does the list contain 5? " + list.contains(5));

    //list.clear();
    //System.out.println("List after clearing: " + list);

    list.isEmpty();
    System.out.println("Is the list empty? " + list.isEmpty());

    list.forEach(x->{
        System.out.println("element: " + x);
    });

    list.remove(Integer.valueOf(6));
    System.out.println(list);
}
   





}
