package com.gl.filemangament;

import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.time.LocalDate;
import java.time.Period;

public class FindAge{

    public static void main(String[] args) {
        try{

        LocalDate today = LocalDate.now();
        LocalDate birthDate = LocalDate.of(2002, 11, 23);

        Period age = Period.between(birthDate, today);

        File file = new File("age.txt");

        

        file.createNewFile();
      FileWriter fileWriter = new FileWriter("age.txt");

        fileWriter.write("Age: " + age.getYears() + " years, " + age.getMonths() + " months, " + age.getDays() + " days");
        fileWriter.close();

        FileReader fileReader = new FileReader("age.txt");
        int readAge;
        while ((readAge = fileReader.read()) != -1) {
            System.out.print((char) readAge);
        }
        
        fileReader.close();

    }
    catch(Exception e){
        e.printStackTrace();
    }
        
    }

    


}


