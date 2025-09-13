public class Circle extends Shape {

   
    public double area(int radius) {
        return Math.PI * radius * radius;
    }

   
    public double volume(int radius) {
       return 0;
    }
    
    public static void main(String[] args) {
        Circle circle = new Circle();

            
        
        System.out.println("Area of the circle: " + circle.area(5));
        System.out.println("Volume of the circle: " + circle.volume(5));
    }
}
