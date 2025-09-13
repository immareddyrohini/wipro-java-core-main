package com.gl.patterns;

public class Team implements Cloneable{

    int age;

    String name;

    public Team(int age, String name){
        this.age = age;
        this.name = name;

    }

    public Team clone (){
       
        try {
            return (Team) super.clone();
        } catch (CloneNotSupportedException e) {
            e.printStackTrace();
            return null;
        }
    }

}



