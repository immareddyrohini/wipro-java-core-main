public class BasicCalc implements Calculator {


    
    public int add(int a, int b) {
        return a + b;
    }

  
    public int divide(int a, int b) {
        return a / b;
    }
    

    public static void main(String[] args) {
        BasicCalc calc = new BasicCalc();
        System.out.println("Sum: " + calc.add(10, 5));
        System.out.println("Division: " + calc.divide(10, 2));
    }


}
