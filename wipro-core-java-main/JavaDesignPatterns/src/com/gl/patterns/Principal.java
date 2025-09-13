package com.gl.patterns;

public class Principal {

    private static Principal onePrincipal;
    public String name;
    public String education;

    private Principal (String name, String education) {
        this.name = name;
        this.education = education;
    }

    public static Principal getInstance(String name, String education) {
        if (onePrincipal == null) {
            onePrincipal = new Principal(name, education);
        }
        return onePrincipal;
    }

}
