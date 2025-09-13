public class Intern extends Developer {
    String education;

    public Intern(String name, int empNo, String gender, int experience, double salary, String education) {
        super(name, empNo, gender, experience, salary);
        this.education = education;
    }

    public static void main(String[] args) {
        Intern intern = new Intern("sai teja", 11, "male", 0, 20000, "B.Tech");

        intern.displayDetails();
    }

}
