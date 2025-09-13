/*Create a class called "School" create an object for student and print its displayDetails and the average */ 
public class School {

    public static void main(String[] args) {
        int[] marks = {85, 90, 78,55,90};
        Student student = new Student("ashrith", 22, marks);
       
        Mark mark = new Mark(){
            @Override
            public double printAverage(int[] marks) {
                return student.printAverage(marks);
            }
        };
        System.out.println("Average Marks: " + mark.printAverage(marks));
        student.displayDetails();
    }

}
