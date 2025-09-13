package com.gl.Examples;

public class PrintPerson {

    public static void main(String[] args) {
        SharedPrinter sharedPrinter = new SharedPrinter();

        PrintTask task1 = new PrintTask("Document 1", 5, sharedPrinter);
        PrintTask task2 = new PrintTask("Document 2", 3, sharedPrinter);
        PrintTask task3 = new PrintTask("Document 3", 2, sharedPrinter);

        task1.start();
        task2.start();
        task3.start();
    }

}
