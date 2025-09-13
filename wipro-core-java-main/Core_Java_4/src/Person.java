/*Create new project called "SchoolManagementOne"

1. Create a class Person with attributes
- name, age
- constructor with name and age
- a method call displayDetails()

2. Create a interface called "Mark" with one function as void printAverage()

3. Create a class called "Student" which will inherit the Person interface and implement Mark interface. It must have a array of marks

4. Create a class called "School" create an object for student and print its displayDetails and the average */
public class Person {

    String name;
    int age;

    public Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public void displayDetails(){
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
    }

}

