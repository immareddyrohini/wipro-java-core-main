public class Geomentry {

    public static void main(String[] args) {
       
        Circle circle = new Circle(5);
        circle.calculateArea();

        Triangle triangle = new Triangle(4, 6);
        triangle.calculateArea();

        Rectangle rectangle = new Rectangle(3, 7);
        rectangle.calculateArea();

    }
    
}
