/*Create a class called "Employee" with attributes 
    - name
    - empNo
    - gender
    Create a class called "Developer" which must inherit the "Employee". The Developer class must have the attributes of
    - experience
    - salary
    Create a class called "Intern" which must inherit the "Developer" class. It has one attribute only
    String education */
public class Employee {
    String name;
    int empNo;
    String gender;

    public Employee(String name, int empNo, String gender) {
        this.name = name;
        this.empNo = empNo;
        this.gender = gender;
    }

    public void displayDetails(){
        System.out.println(name+ " "+empNo+" "+ gender);
    }
}
