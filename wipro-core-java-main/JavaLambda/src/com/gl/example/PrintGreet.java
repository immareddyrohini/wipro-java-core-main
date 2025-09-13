package com.gl.example;

public class PrintGreet extends Thread{

    String message;
    int count;

    public PrintGreet(String message, int count){
        this.message = message;

        this.count =count;
    }


    public synchronized void run(){

        for(int i=0; i<count; i++){
            System.out.println(message + " " );
        }
    }

    public static void main(String[] args) {
        PrintGreet greet = new PrintGreet("Hello",10);
        PrintGreet greet2 = new PrintGreet("Hai",5);

        greet.start();
        greet2.start();
        
    }



}
