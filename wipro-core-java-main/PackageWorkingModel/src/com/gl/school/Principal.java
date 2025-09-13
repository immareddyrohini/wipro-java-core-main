package com.gl.school;

public class Principal {

    public static void main(String[] args) {
        Teacher teacher = new Teacher();
        teacher.name = "John Doe"; // Accessible
       // teacher.age = 30; // Not accessible, private member
         teacher.gender ="female";
    }

}
