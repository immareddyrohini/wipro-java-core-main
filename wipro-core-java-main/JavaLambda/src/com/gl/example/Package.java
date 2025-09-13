/*Create a class called "Package" with generics to accept height, width, length
We need a function to find the volume of the packages and return it
Create a class called "Courier" to have the main function */
package com.gl.example;

public class Package<T extends Number, M extends Number, L extends Number> {

    private T height;
    private M width;
    private L length;

    public Package(T height, M width, L length) {
        this.height = height;
        this.width = width;
        this.length = length;
    }

     T getHeight() {
        return height;
    }

    M getWidth() {
        return width;
    }

    L getLength() {
        return length;
    }

    public void setHeight(T height) {
        this.height = height;
    }

    public void setWidth(M width){
        this.width = width;
    }

    public void setLength(L length) {
        this.length = length;
    }

    public double calculateVolume() {
        return height.doubleValue() * width.doubleValue() * length.doubleValue();
    }
}




