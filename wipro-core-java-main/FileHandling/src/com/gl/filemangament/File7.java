package com.gl.filemangament;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
public class File7 {


    public static void main(String[] args) {
        try{

            FileReader fileReader = new FileReader("cricket.txt");
            BufferedReader br = new BufferedReader(fileReader);

            String line;
            while((line = br.readLine()) != null){
                System.out.println(line);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }




}
