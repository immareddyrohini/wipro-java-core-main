package com.gl.collections;
import java.util.Stack;

public class StackExample {

    public static void main(String[] args) {
        Stack<String> stack = new Stack<>();

        stack.push("apple");
        stack.push("banana");
        stack.push("cherry");
        stack.push("banana");
        System.out.println("Stack after pushing elements: " + stack);

      
        System.out.println("popped item: " + stack.pop());
        System.out.println("Stack after popping an element: " + stack);

        stack.peek();
        System.out.println("Top element after peek: " + stack.peek());
    }

}
