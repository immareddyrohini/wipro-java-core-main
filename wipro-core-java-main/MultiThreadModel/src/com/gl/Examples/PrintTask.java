package com.gl.Examples;

public class PrintTask extends Thread {

    public String content;
    public int pageCount;
    SharedPrinter sharedPrinter;

    public PrintTask(String content, int pageCount, SharedPrinter sharedPrinter) {
        this.content = content;
        this.pageCount = pageCount;
        this.sharedPrinter = sharedPrinter;
    }

    public void run() {
        sharedPrinter.printDetails(content, pageCount);
    }

}
