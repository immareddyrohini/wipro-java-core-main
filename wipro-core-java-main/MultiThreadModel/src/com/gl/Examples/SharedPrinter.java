package com.gl.Examples;

public class SharedPrinter {

    public synchronized void printDetails(String content, int pageCount){
        for(int i=0; i<pageCount; i++){
            System.out.println(Thread.currentThread().getName() + " is printing: " + content + " on page " + (i));

            try{
                Thread.sleep(1000); // Simulating time taken to print each page
            } catch (InterruptedException e) {
                System.out.println("Printing interrupted for " + Thread.currentThread().getName());
            }
        }

    }

}
