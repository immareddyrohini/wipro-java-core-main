public class Car extends Vehicle {

public void startEngine(){
    System.out.println("Car engine started.");
}

public void stopEngine(){
    System.out.println("Car engine stopped.");
}


public static void main(String[] args) {
    Car car = new Car();
    car.displayWelcomeMessage();
    car.startEngine();
    car.stopEngine();
}
}
