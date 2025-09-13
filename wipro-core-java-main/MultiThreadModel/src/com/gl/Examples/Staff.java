package com.gl.Examples;

public class Staff {

    public static void main(String[] args) {
        Thread staff1Thread = new Thread(new Printer(10,30,"sai teja"));
        Thread staff2Thread = new Thread(new Printer(20,50,"Ravi teja"));
        Thread staff3Thread = new Thread(new Printer(10,50,"shiva karthik"));

        staff1Thread.start();
        staff2Thread.start();
        staff3Thread.start();
    }

}
