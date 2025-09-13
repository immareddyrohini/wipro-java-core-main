package com.gl.Examples;

import javax.management.RuntimeErrorException;

public class Elevator {

   public synchronized void useElevator(int x, int y, String name) {

        try{
        for (int i = x; i <= y; i++) {
            System.out.println("person : " + name + " is using the elevator from floor " + i + " to floor " + y);

                if(Thread.currentThread().getName().equalsIgnoreCase("sai teja") && i ==3){
                    
                    throw new RuntimeException("crashing the first thread");
                }
                
                //Thread.sleep(1000);
            } 
            
        }
        catch (Exception e) {
                System.out.println("An error occurred while using the elevator: " + e.getMessage());
            }
    }

}
