package com.gl.example;

public class TestMyOwnException {

     int age;

     public TestMyOwnException(int age) {
        this.age = age;
     }

    public void checkAge() throws MyOwnException{
        if(age<18){
            throw new MyOwnException("Age must be 18 or older.");
        } else {
            System.out.println("Age is valid: " + age);
        }
    }

    public static void main(String[] args) {
        TestMyOwnException test = new TestMyOwnException(17);
        try {
            test.checkAge();
        } catch (MyOwnException e) {
            System.out.println("Caught exception: " + e.getMessage());
        }
    }

}
