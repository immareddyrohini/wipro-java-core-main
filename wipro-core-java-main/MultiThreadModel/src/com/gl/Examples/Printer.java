package com.gl.Examples;

public class Printer implements Runnable{
    int x;
    int y;
    String name;

    public Printer(int x, int y, String name){
        this.x=x;
        this.y=y;
        this.name=name;
    }

    public void run(){

        for(int i=x; i<=y; i++){
            System.out.println( name + " is printing page number: " + i);
        }
    }

}
