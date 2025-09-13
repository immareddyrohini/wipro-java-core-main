package com.gl.patterns;

public class CourseCreater {

    public static void main(String[] args) {

        // Using the CourseBuilder to create a Course instance
        // This demonstrates the Builder design pattern
        Course course = new Course.CourseBuilder().setName("Java Design Patterns").setTrainer("John Doe")
                .build();

        course.displayCourseDetails();
    }

}
