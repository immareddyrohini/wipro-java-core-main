package com.gl.Examples;

public class Luggage extends Thread {

    int x; 
    int y;
    String name; 
    Elevator elevator;

    public Luggage(int x, int y, String name, Elevator elevator) {
        this.x = x;
        this.y = y;
        this.name = name;
        this.elevator = elevator;
    }

    public void setname(String name) {
        this.name = name;
    }

    public void run() {
        elevator.useElevator(x, y, name);
    }

}
