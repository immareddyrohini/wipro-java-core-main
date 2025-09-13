public class Developer extends Employee {
    int experience;
    double salary;

    public Developer(String name, int empNo, String gender, int experience, double salary) {
        super(name, empNo, gender);
        this.experience = experience;
        this.salary = salary;
    }

     

    public static void main(String[] args) {
        Developer dev = new Developer("sai teja", 12, "male",1,30000);
        dev.displayDetails();
    }

}
