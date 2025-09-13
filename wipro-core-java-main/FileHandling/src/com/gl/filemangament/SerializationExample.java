package com.gl.filemangament;

import java.io.FileOutputStream;
import java.io.ObjectOutputStream;
import java.io.IOException;

public class SerializationExample {

    public static void main(String[] args) {
        

        try{

            BankTransfer bankTransfer = new BankTransfer("sai teja", "ravi teja", "123456789", "passwprd");

            FileOutputStream fileout = new FileOutputStream("bank.ser");

            ObjectOutputStream out = new ObjectOutputStream(fileout);

            out.writeObject(bankTransfer);

            out.close();
            fileout.close();
            System.out.println("Serialization completed successfully.");
        }
        catch(IOException e){
            System.out.println("An error occurred: " + e.getMessage());
        }
    }

}
