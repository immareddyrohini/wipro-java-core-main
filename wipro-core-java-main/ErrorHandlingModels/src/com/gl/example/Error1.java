package com.gl.example;

public class Error1 {

    public static void main(String[] args) {
        int[] numbers = {1, 2, 3, 4, 5};

        try{
            System.out.println(numbers[0]);
            System.out.println(numbers[1]);
            System.out.println(numbers[2]);
            System.out.println(numbers[3]);
            System.out.println(numbers[4]);
            int a = 10/0;
            System.out.println(numbers[5]);
        }
       
        catch(ArrayIndexOutOfBoundsException e){
            System.out.println("ArrayIndexOutOfBoundsException: " + e.getMessage());
        }
        catch(ArithmeticException e){
            System.out.println("ArithmeticException: " + e.getMessage());
        }
         catch(Exception e){
            System.out.println("Error: " + e.getMessage());
        }
        finally {
            System.out.println("This block always executes.");
        }
        System.out.println("Program continues after the exception.");
    }

}
