package com.gl.collections;

import java.util.ArrayDeque;

public class Deque {

    public static void main(String[] args) {
        ArrayDeque<Integer> deque = new ArrayDeque<>();

        deque.add(10);
        deque.add(20);
        deque.add(30);
        System.out.println("Elements in the deque: " + deque);

        deque.push(5);
        System.out.println("After pushing 5: " + deque);

        System.out.println("Popped element: " + deque.pop());
        System.out.println("After popping an element: " + deque);
        
        System.out.println(deque.peekFirst() + " is the first element in the deque");
        System.out.println(deque.peekLast() + " is the last element in the deque");
    }

}
