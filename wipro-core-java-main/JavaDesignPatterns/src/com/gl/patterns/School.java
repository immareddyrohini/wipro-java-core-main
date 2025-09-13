package com.gl.patterns;

public class School {

    public static void main(String[] args) {

        // Example usage of the Singleton Principal class
        Principal principal = Principal.getInstance("John Doe", "PhD in Education");
        System.out.println("Principal Name: " + principal.name);
        System.out.println("Principal Education: " + principal.education);

       
    }

}
