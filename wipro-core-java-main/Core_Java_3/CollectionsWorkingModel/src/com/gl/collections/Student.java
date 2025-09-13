package com.gl.collections;

import java.util.LinkedList;

public class Student {
    String name;
    int age;

    public Student(String name, int age) {
        this.name = name;
        this.age = age;

    }


    public static void main(String[] args) {
        LinkedList<Student> students  =new LinkedList<>();
        students.addFirst(new Student("Poorna", 5));
        students.add(new Student("Ashok",10));
        students.add(new Student("Ramya", 12));
        students.add(new Student("Siva", 12));
        students.addLast(new Student("kavi", 8));
        System.out.println("Students in the list: ");
        for (Student student : students) {
            System.out.println("Name: " + student.name + ", Age: " + student.age);
        }

    }

}
