public class Automobile {

    String type;
   public int wheelCount;


    public Automobile(String type, int wheelCount) {
        this.type = type;
        this.wheelCount = wheelCount;
    }

    public void moveForward(){
        System.out.println("moving forward >>>>");
    }
    public void moveBackward(){
        System.out.println("moving backward >>>>");
    }

    public void stop(){
        System.out.println("Engine stopped");
    }

    public void start(){
        System.out.println("Engine started");
    }
    
}
