package com.gl.wrapperclass;
import java.util.List;
import java.util.Scanner;
import java.util.ArrayList;


public class WrapperSample1 {

    public static void main(String[] args) {

        List<Integer> list = new ArrayList<>();
             Scanner sc= new Scanner(System.in);

             int n = sc.nextInt();
        
        for(int i=0; i<n; i++){
            int a = sc.nextInt();
            list.add(a);
        }

        int sum =0;
        for(int i: list){
            sum += i;
        }
      

        int average = sum / list.size();
        System.out.println("Sum: " + sum);
        System.out.println("AVERAGE: "+ average);



        Integer obj = Integer.valueOf(10);
        Integer obj2 = Integer.valueOf(Integer.parseInt("hello"));
       
    }

    

}
