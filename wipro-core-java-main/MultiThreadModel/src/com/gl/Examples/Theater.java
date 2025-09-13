package com.gl.Examples;

public class Theater implements Runnable {

   String movieName;
   int movieLength;

   public Theater(String movieName, int movieLength) {
       this.movieName = movieName;
       this.movieLength = movieLength;
   }


   public void run(){

    for( int i =0; i<= movieLength; i++){


        try {
            if (i == 10) {
                Thread.sleep(10000);
                System.out.println("Movie " + movieName + " is sleeping for 10 seconds at time: " + i + " minutes");
            }
            
        } catch (InterruptedException e) {
            System.out.println("Thread interrupted: " + e.getMessage());
        }
    }
    System.out.println("Movie " + movieName + " has finished playing.");

   }

}
