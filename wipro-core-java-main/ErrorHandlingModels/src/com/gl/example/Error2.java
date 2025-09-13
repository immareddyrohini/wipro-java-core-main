package com.gl.example;

public class Error2 {


    
    public void controllTest(int a, int b){
     try{
           
         testArray(new int[]{1,2,3,4,5});
            int c = a/b;
            System.out.println(c);
        }

       
       catch(ArithmeticException e){
           System.out.println("ArithmeticException: " + e.getMessage());
       }
       finally {
           System.out.println("This Division block always executes.");
       }
       
    }

    public void testArray(int[] numbers) {
        try {
            System.out.println(numbers[0]);
            System.out.println(numbers[1]);
            System.out.println(numbers[2]);
            System.out.println(numbers[3]);
            System.out.println(numbers[4]);
            System.out.println(numbers[5]); // This will cause an ArrayIndexOutOfBoundsException
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("ArrayIndexOutOfBoundsException: " + e.getMessage());
        } finally {
            System.out.println("This Array block always executes.");
        }
    }


    public static void main(String[] args) {
        Error2 error2 = new Error2();
        error2.controllTest(10, 0);
        System.out.println("Program continues after the exception.");
    }
   }



