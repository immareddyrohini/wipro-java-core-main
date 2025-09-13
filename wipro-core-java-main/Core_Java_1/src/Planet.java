public class Planet {

    private String name;
    private int diameter;
    private int distance;


    public Planet(String name, int diameter, int distance) {
        this.name = name;
        this.diameter = diameter;
        this.distance = distance;
    }

    public void setName(String name){
        this.name = name;
    }

    public void setDiameter(int diameter){
        this.diameter = diameter;
    }

    public void setDistance(int distance){
        this.distance = distance;
    }

    public String getName(){
        return name;
    }
    public int getDiameter(){
        return diameter;
    }
    public int getDistance(){
        return distance;
    }

}
