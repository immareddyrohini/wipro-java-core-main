package com.gl.patterns;

public class Geomentry {

    public static void main(String[] args) {

        //This is the example of factory pattern
        //where we are hidding or wrapping up(encapsulation) the classes information by using shapefactory class
        ShapeFactory shapeFactory = new ShapeFactory();

        Shape circle = ShapeFactory.getShape("Circle");

        Shape rectangle = ShapeFactory.getShape("Rectangle");

        

        circle.draw();

        rectangle.draw();

    }

}
