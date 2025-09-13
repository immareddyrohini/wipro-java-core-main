package com.gl.filemangament;
import java.io.FileWriter;
import java.io.IOException;
public class File2 {
   

    public static void main(String[] args) {

        
        try{
            FileWriter writer = new FileWriter("cricket.txt", true);

            writer.write("\nThis is first line");
            writer.write("\nThis is second line");

          int[] arr = {1,2,3};
          int sum =0;
          //for(int i: arr){
              //sum = sum+i;
         // }
            for(int i=0; i<arr.length; i++){
                sum += arr[i];
            }
          
          writer.write("\nsum of array is : "+ sum);
           writer.close();
            System.out.println("Successfully wrote to the file.");
           
        }catch(IOException e){
            System.out.println("an error occurred."+ e.getMessage());
        }
        catch(ArrayIndexOutOfBoundsException e){
            System.out.println("Array index is out of bounds: " + e.getMessage());
        }
    }

}
