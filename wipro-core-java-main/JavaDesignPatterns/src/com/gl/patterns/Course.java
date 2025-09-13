package com.gl.patterns;

public class Course {

    private String name;

    private String trainer;
    private int duration;
    private int fee;

    public void displayCourseDetails() {
        System.out.println("Course Name: " + name);
        System.out.println("Trainer: " + trainer);
        System.out.println("Duration: " + duration + " weeks");
        System.out.println("Fee: $" + fee);
    }

    private Course(CourseBuilder builder){
        this.name = builder.name;
        this.trainer = builder.trainer;
        this.duration = builder.duration;
        this.fee = builder.fee;
    }


    public static class CourseBuilder{

   public String name;

    public String trainer;
    public int duration;
    public int fee;

    public CourseBuilder setName(String name) {
        this.name = name;
        return this;
    }

    public CourseBuilder setTrainer(String trainer) {
        this.trainer = trainer;
        return this;
    }

    public CourseBuilder setDuration(int duration) {
        this.duration = duration;
        return this;
    }

    public CourseBuilder setFee(int fee) {
        this.fee = fee;
        return this;
    }

    public Course build(){
        return new Course(this);
    }
}

}
