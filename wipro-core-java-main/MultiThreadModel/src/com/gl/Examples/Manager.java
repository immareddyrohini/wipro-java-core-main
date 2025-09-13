package com.gl.Examples;

public class Manager {

    public static void main(String[] args) {
        Thread movie1 = new Thread(new Theater("Inception", 100));
        Thread movie2 = new Thread(new Theater("shutter island", 90));
        Thread movie3 = new Thread(new Theater("catch me if you can", 80));

        movie1.start();
        movie2.start();
        movie3.start();
    }

}
