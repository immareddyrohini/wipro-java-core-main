/*Create a class called "Student" to store name, age, gender 5 marks.

Create 4 student object and store in linkedlist. Using for loop print the student information along with their total and average. */
package com.gl.collections;
import java.util.LinkedList;

public class Student2 {
    String name;
    int age;
    String gender;
    int[] marks;

    public Student2(String name, int age, String gender, int[] marks) {
        this.name = name;
        this.age = age;
        this.gender = gender;
        this.marks = marks;
    }

   

    public static void main(String[] args) {
        LinkedList<Student2> students = new LinkedList<>();

        students.add(new Student2("rahul", 20, "male", new int[]{85, 90, 78, 92, 88}));
        students.add(new Student2("ravi", 22, "male", new int[]{75, 80, 68, 72, 78}));
        students.add(new Student2("ashrith", 21, "male", new int[]{95, 100, 88, 92, 90}));
        students.add(new Student2("sai teja", 22, "female", new int[]{65, 70, 58, 62, 68}));

        for (Student2 student : students) {
            int total = 0;
            for (int mark : student.marks) {
                total += mark;
            }
            double average = total / 5.0;
            System.out.println("Name: " + student.name + ", Age: " + student.age + ", Gender: " + student.gender);
            System.out.println("Total Marks: " + total + ", Average Marks: " + average);
        }

    }

}
