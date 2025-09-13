public class Rectangle extends Shape {

    int length;
    int breadth;

    public Rectangle(int length, int breadth) {
        this.length = length;
        this.breadth = breadth;
    }

   

    public void calculateArea() { 
       
        System.out.println("Area of the rectangle: " + (length * breadth));
    }

}
