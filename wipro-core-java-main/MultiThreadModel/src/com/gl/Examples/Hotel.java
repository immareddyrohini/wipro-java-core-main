package com.gl.Examples;

public class Hotel {

    public static void main(String[] args) {
        
        Elevator elevator = new Elevator();

        
        Luggage person1 = new Luggage(1, 5, "sai teja", elevator);
        Luggage person2 = new Luggage(2, 6, "ravi teja", elevator);
        Luggage person3 = new Luggage(3, 7, "shiva karthik", elevator);

    
        person1.start();
        person2.start();
        person3.start();
    person1.setName("sai teja");

    //person1.setPame("sai");

   // person3.setPriority(1);
    //person1.setPriority(3);

   // System.out.println("Person 1: " + person1.getName());
       // System.out.println("Person 2: " + person2.getName());
    
        
    }

}
