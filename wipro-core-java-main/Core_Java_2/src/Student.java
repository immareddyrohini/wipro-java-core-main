public class Student {

    int age;
    String name;
    private int m1;
    private int m2;
    private int m3;
    

    public Student(int age, String name) {
        this.age = age;
        this.name = name;
    }
       


    public Student(int age, String name, int m1, int m2, int m3) {
        this.age = age;
        this.name = name;
        this.m1 = m1;
        this.m2 = m2;
        this.m3 = m3;
    }


    public int getM1() {
        return m1;
    }
    public void setM1(int m1) {

        if(m1 < 0){
         this.m1 =0;
        }
        else if(m1 > 100)
        this.m1 = 100;
        else{
            this.m1 = m1;
        }
    }
    public int getM2() {
        return m2;
    }
    public void setM2(int m2) {
       if(m2 < 0){
         this.m2 =0;
        }
        else if(m2 > 100)
        this.m2 = 100;
        else{
            this.m2 = m2;
        }
    }
    public void setM3(int m3){
        if(m3 < 0){
            this.m3 = 0;
        }
        else if(m3 > 100){
            this.m3 = 100;
        }
        else{
            this.m3 = m3;
        }
    }

    public int getM3() {
        return m3;
    }


    public void printDetails(){
        System.out.println("name: " + name);
        System.out.println("age: " + age);
        System.out.println("marks 1: " + m1);
        System.out.println("marks 2: " + m2);
        System.out.println("marks 3: " + m3);

        int total = m1 + m2 + m3;
        System.out.println("total marks: " + total);

        int avg = (m1 + m2 + m3) / 3;
        System.out.println("average marks: " + avg);


    }

    public static void main(String[] args) {
        Student student = new Student(22, "sai teja", 85, 90, 95);
        student.printDetails();

        
        student.setM1(120);
        student.setM2(-10);
        student.setM3(75); 

        System.out.println("marks after updating: ");
        student.printDetails();
    }

}
