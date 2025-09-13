package com.gl.example;

public class Student {
    public static void main(String[] args) {

        // Using anonymous classes
        //to implement the Human interface
        Human student = new Human(){

            public void sleep(){
                System.out.println("student is sleeping");
            }

            public void walk(){
                System.out.println("student is walking");
            }
        };


        Animal animal = new Animal(){
            public void makeSound() {
                System.out.println("Animal makes sound");
            }
        };

        animal.eat();
        animal.makeSound();

        student.sleep();
        student.walk();
    }

}
