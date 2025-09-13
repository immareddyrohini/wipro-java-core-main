package com.gl.example;

public class Sample1 {

// This method handles the exception internally and prints an error message
    public static void divide1(int a, int b){
        try{
            int result = a/b;
            System.out.println("Result: "+ result);
        }
        catch(ArithmeticException e){
           System.out.println("the error is :" + e.getMessage());
        }
    }

    // This method does not handle the exception, it will propagate it to the caller
    public  static void divide2(int a, int b) throws ArithmeticException{
         int result = a/b;
            System.out.println("Result: "+ result);
    } 

    // This method throws an exception if division by zero is attempted
    public static void divide3(int a, int b){
        if(b == 0){
            throw new ArithmeticException("Division by zero is not allowed");
            //System.out.println("Division by zero is not allowed");
        } else {
            int result = a / b;
            System.out.println("Result: " + result);
        }
    }

    public static void main(String[] args) {
        try{
            divide2(5,0);
        }
        catch(ArithmeticException e){
            System.out.println("the error is :" + e.getMessage());
        }
    }
}
