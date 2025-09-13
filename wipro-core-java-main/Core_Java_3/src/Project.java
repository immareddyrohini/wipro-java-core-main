public class Project {

    int projectCode;
    Skill[] skills;
    Employee[] employees;

    public Project(int projectCode, Skill[] skills, Employee[] employees) {
        this.projectCode = projectCode;
        this.skills = skills;
        this.employees = employees;
    }

    public void printDetails(){
        System.out.println("Project code: "+ this.projectCode);
        System.out.println("skills present: ");
        for(Skill skill : this.skills){
            System.out.println("Skill: " + skill.skillName);
        }
        System.out.println("Employees in this project:");
        for(Employee emp : this.employees){
            System.out.println("employee name: " + emp.name + " ," + "employee number: " +
             emp.empNumber + " ," + "employee gender: " + emp.gender);
        }
    }

    public static void main(String[] args) {

        Skill[] skills = new Skill[2];
        skills[0] = new Skill("java");
        skills[1] =  new Skill("python");
        
        Employee[] employees = new Employee[2];
        employees[0] = new Employee("ravi teja", 1, "male");
        employees[1] = new Employee("sai teja", 2, "male");

        Project project = new Project(101, skills, employees);
        project.printDetails();

    }

}
