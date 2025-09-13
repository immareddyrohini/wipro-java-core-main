public class Batch {

    int batchCode;
    Course[] courses;
    Trainer trainer;
    Student[] students;

    public Batch(int batchCode, Course[] courses, Trainer trainer, Student[] students){
        this.batchCode = batchCode;
        this.courses= courses;
        this.trainer = trainer;
        this.students = students;
    }

    public void printDetails(){
        System.out.println("Batch Code: " + this.batchCode);
        System.out.println("Batch Trainer: " + this.trainer.name + ", Age: " + this.trainer.age + ", Employee Code: " + this.trainer.empCode);
        System.out.println("Courses in this batch:");
        for(Course course : courses){
        System.out.println("Course Name: " + course.courseName + ", Course Code: " + course.courseCode );
        }
        System.out.println("Students in this batch:");
        for(Student student: students){
            System.out.println("Student Name: " + student.name + ", Student Code: " + student.studentCode + ", Age: " + student.age);
        }
        }
    

    public static void main(String[] args) {
        Course[] courses = new Course[2];
        courses[0] = new Course("java", 1);
        courses[1] = new Course("python", 2);

        Student[] students = new Student[2];
        students[0] = new Student("ravi teja", 22, 1);
        students[1] = new Student("sai teja", 22, 2);

        Trainer trainer = new Trainer("Ashok Raj", 28, 55);
        Batch batch = new Batch(2, courses, trainer, students);
        batch.printDetails();


    }
}
    

