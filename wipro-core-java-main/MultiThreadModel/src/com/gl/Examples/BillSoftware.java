package com.gl.Examples;

public class BillSoftware {

    public static void main(String[] args) {
     
        Communication comm1 = new Communication("File Transfer", "Print", 3);
        Communication comm2 = new Communication("file transfer", "SMS", 7);

        comm1.start();
        comm2.start();
      
    }

}
