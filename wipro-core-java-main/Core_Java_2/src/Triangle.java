public class Triangle extends Shape {

    int base;
    int height;
public Triangle(int base, int height) {
        this.base = base;
        this.height = height;
    }
   

    public void calculateArea() {
        
        System.out.println("Area of the triangle: " + (0.5 * base * height));
    }
    
}
