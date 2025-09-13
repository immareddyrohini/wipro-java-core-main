public class AssignmentResult {
    public static void main(String[] args) {
        Assignment assignment = new Assignment(60, 10,20 );
        System.out.println("Total Marks: " + assignment.totalMarks());
        System.out.println("Average: " + assignment.averageMarks()); 
        assignment.getGrad();
    }
    
}
