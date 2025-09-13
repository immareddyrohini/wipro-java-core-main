package com.gl.example;

public class GenericsExample<T extends Number> {

    private T side;

    

    public T getSide() {
        return side;
    }

    public void setSide(T side) {
        this.side = side;
    }

    public double calculateArea() {
        double myside = side.doubleValue();
        return myside* myside;
    }

   
}
