public class Employee implements Human,Worker {

    public void eat() {
        System.out.println("Employee is eating.");
    }

    public void greetingMessage() {
        System.out.println("Hello, I am an employee.");
    }

    public int add(int a, int b) {
        return a + b;
    }
    
    public void makeEntry(){
        System.out.println("Employee has made an entry.");
    }


    public static void main(String[] args) {
        Employee emp = new Employee();
        emp.eat();
        emp.greetingMessage();
        System.out.println("Sum: " + emp.add(5, 10));
        emp.makeEntry();
    }
}
