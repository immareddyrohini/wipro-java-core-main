package com.gl.patterns;

public class TeamMember {


    public static void main(String[] args) {
        Team defaultTeam  = new Team(25, "Development Team");

        Team t1 = new Team(23, "QA Team");
         
        //this is prototype pattern
        //we are cloning the default team and t1
        Team t2 = defaultTeam.clone();

        Team t3 = t1.clone();

        System.out.println("Default Team: " + defaultTeam.name + ", Age: " + defaultTeam.age);
        System.out.println("Team 1: " + t1.name + ", Age: " + t1.age);
        System.out.println("Cloned Default Team: " + t2.name + ", Age: " + t2.age);
        System.out.println("Cloned Team 1: " + t3.name + ", Age: " + t3.age);
    }
}
