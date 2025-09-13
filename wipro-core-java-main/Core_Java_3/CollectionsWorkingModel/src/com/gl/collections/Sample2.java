package com.gl.collections;

import java.util.LinkedList;

public class Sample2 {

    public static void main(String[] args) {
        LinkedList<Integer> list = new LinkedList<>();

        list.add(1);
        list.add(2);
        list.add(3);
        list.add(4);

        System.out.println(list);

        list.addFirst(10);
        System.out.println("After adding first: " + list);

        list.addLast(20);
        System.out.println("After adding last: " + list);

        list.removeFirst();
        System.out.println("After removing first: " + list);

        list.removeLast();
        System.out.println("After removing last: " + list);

        list.getFirst();
        System.out.println("First element: " + list.getFirst());

        list.getLast();
        System.out.println("Last element: " + list.getLast());

        list.get(2);
        System.out.println("Element at index 2: " + list.get(2));

    }

}
