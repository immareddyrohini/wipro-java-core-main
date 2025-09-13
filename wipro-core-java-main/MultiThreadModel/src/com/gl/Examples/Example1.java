package com.gl.Examples;

public class Example1 implements Runnable{

    int max;
    String name;


    public Example1(int max, String name) {
        this.max = max;
        this.name = name;
    }

    public void run(){
        try{
        int count =0;
        while(count <= max){
            System.out.println("Count: " + count + ", Name: " + name);

            if(count == 5){
                Thread.sleep(2000);
                System.out.println("Thread " + name + " is sleeping for 2 seconds at count: " + count);
            }
            count++;
        }
    }
    catch(InterruptedException e){
            e.printStackTrace();
        }
    }

    void printdetails(){
        System.out.println("this is only demo");
    }

    public static void main(String[] args) {
        
        Thread shipThread = new Thread(new Example1(10, "Ship"));
        Thread rockThread = new Thread(new Example1(10, "rocket"));

        shipThread.start();
        rockThread.start();
    }



}
