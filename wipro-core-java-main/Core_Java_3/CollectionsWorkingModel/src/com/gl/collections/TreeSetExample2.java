package com.gl.collections;

import java.util.TreeSet;

public class TreeSetExample2 {

    public static void main(String[] args) {
        TreeSet<Integer> numbers = new TreeSet<>();
        numbers.add(10);
        numbers.add(20);
        numbers.add(30);
        numbers.add(40);

        System.out.println("First number in the TreeSet: " + numbers.first());
        System.out.println("Last number in the TreeSet: " + numbers.last());
        System.out.println("Numbers in the TreeSet: " + numbers);
        System.out.println("Higher than 20: " + numbers.higher(20));
        System.out.println("Size of TreeSet: " + numbers.size());
        System.out.println("Descending order of TreeSet: " + numbers.descendingSet());
        System.out.println("Subset from 20 to 30: " + numbers.subSet(20, false, 40, true));
        System.out.println("HeadSet up to 30: " + numbers.headSet(30, true));
        System.out.println("TailSet from 30: " + numbers.tailSet(30, true));
    }

}
