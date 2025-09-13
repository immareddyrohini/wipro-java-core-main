public class Car extends Automobile {

   
    String color;

    public Car(String type, int wheelCount, String color) {
          super(type, wheelCount);
          this.color = color;
    }


    public static void main(String[] args) {
        Car car = new Car("mustang",4, "black");
        car.start();
        car.moveForward();
        car.stop();
        System.out.println(car.wheelCount);
    }






    
}
