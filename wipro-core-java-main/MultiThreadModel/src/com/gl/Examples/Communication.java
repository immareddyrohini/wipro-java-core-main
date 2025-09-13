package com.gl.Examples;

public class Communication extends Thread{

    String message;
    String mode;
    int timeTaken;

    public Communication(String message, String mode, int timeTaken) {
        this.message = message;
        this.mode = mode;
        this.timeTaken = timeTaken;
    }

    public void run(){
        int count =0;
        while(count <=timeTaken){
            System.out.println("Sending message: " + message + " in " + mode + " mode");
            count++;
           
        }
    }

}
