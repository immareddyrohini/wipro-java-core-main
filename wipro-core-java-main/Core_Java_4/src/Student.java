public class Student extends Person implements Mark {

    
     int[] marks;


    public Student(String name, int age, int[] marks) {
        super(name, age);
        this.marks = marks;
    }

   
    public double printAverage(int[] marks) {
        if ( marks.length == 0) {
            return 0.0;
        }
        double sum = 0.0;
        for (int mark : marks) {
            sum = sum + mark;
        }
        return sum / marks.length;
    }

    public void displayDetails(){
        System.out.println("Name:" +name);
        System.out.println("Age:" +age);
        System.out.println("Average Marks: " + printAverage(marks));
    }

   

}
