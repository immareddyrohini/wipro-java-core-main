package com.gl.filemangament;
import java.io.File;
import java.io.IOException;
public class File1 {


    public static void main(String[] args) {

        try{
        File file = new File("cricket.txt");
          
        if(file.exists()){
            System.out.println("File already exists.");
        }
        else{
             file.createNewFile();
        }
    }catch(IOException e){
        System.out.println("an error occurred."+ e.getMessage());
    }

        
    }

}
