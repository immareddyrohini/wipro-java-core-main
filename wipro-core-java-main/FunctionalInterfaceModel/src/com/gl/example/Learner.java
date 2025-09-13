package com.gl.example;

import java.util.function.BiFunction;
import java.util.function.Function;
import java.util.function.Predicate;

public class Learner {

    public static void main(String[] args) {

        //functional interface for basic calculator operations
        // This interface defines a single abstract method for performing an operation on two integers
        BasicCalculator add = (a,b) -> a+b;

        BasicCalculator sub = (a,b)-> a-b;

        // Using BiFunction to add two strings
        // Note: This is not a functional interface, but demonstrates a similar concept
        // BiFunction<String, String, String> is a functional interface that takes two strings and returns a string
        // we don't have a functional interface for string addition in the original code
        //no need to create the functional interface  to use inbuilt interface functions
        BiFunction<String, String, String> addString = (s1, s2) -> s1+s2;


        // Using Function to add a string to a fixed string
        // This is a functional interface that takes one string and returns another string
        Function<String, String> addStringFunction = (s1) -> s1 + "world";


        // Using Predicate to check if a string is empty
        // Predicate is a functional interface that takes one argument and returns a boolean
        Predicate<String> greetValid = greetMessage -> greetMessage.isEmpty();

        System.out.println("addition: " + add.operation(5,6));
        System.out.println("subtraction: " + sub.operation(8,6));

        System.out.println("String addition: " + addString.apply("Hello, ", "World!"));
        System.out.println("String addition using Function: " + addStringFunction.apply("Hello, "));
        System.out.println("String is empty or not: " + greetValid.test("hello!"));
    }

}
