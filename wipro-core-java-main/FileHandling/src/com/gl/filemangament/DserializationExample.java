package com.gl.filemangament;
import java.io.FileInputStream;
import java.io.ObjectInputStream;

public class DserializationExample {

    public static void main(String[] args) {
        try{


            FileInputStream fin = new FileInputStream("bank.ser");

            ObjectInputStream obj = new ObjectInputStream(fin);


            BankTransfer bankTransfer = (BankTransfer)obj.readObject();


            System.out.println("From: " + bankTransfer.fromName + ", To: " +
             bankTransfer.toName + ", Account: " + bankTransfer.TransferAccount + ", Password: " + bankTransfer.password);
        }
        catch(Exception e){
            System.out.println("An error occurred: " + e.getMessage());
        }
    }

}
