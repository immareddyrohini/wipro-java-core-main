/*Create a class called "Person" with attributes
name, gender and age

Create two custom exceptions
1. InvalidAge
2. InvalidGender

if the age is less than 18 throw the exception as InvalidAge
if the gender is other than Male and Female throw the exception as InvalidGender

thee exception must be thrown from the setter function.

donot create constructor for this class */
package com.gl.collections;

public class Person {

    String name;
    String gender;
    int age;

    public void setAge(int age) throws MyOwnException {
        if (age < 18) {
            throw new MyOwnException("Invalid Age: " + age);
        }
        this.age = age;
    }

   

    public void setGender(String gender) throws MyOwnException {
        if (!gender.equalsIgnoreCase("Male") && !gender.equalsIgnoreCase("Female")) {
            throw new MyOwnException("Invalid Gender: " + gender);
        }
        this.gender = gender;
   
     }
    

     public static void main(String[] args) {
        Person person = new Person();
        try {
            person.setAge(19);
        } catch (MyOwnException e) {
            System.out.println(e.getMessage());
        }

        try {
            person.setGender("male");
        } catch (MyOwnException e) {
            System.out.println(e.getMessage());
        }

        System.out.println(person.age);
        System.out.println(person.gender);

       
     }

    

}
