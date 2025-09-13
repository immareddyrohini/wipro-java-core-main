package com.gl.collections;

import java.util.Map;
import java.util.TreeMap;

public class TressMap1 {

    public static void main(String[] args) {
        TreeMap<Integer, Student> map = new TreeMap<>();

        map.put(1, new Student("sai teja", 20));
        map.put(2, new Student("ravi", 22));
        map.put(3, new Student("sai", 21));
        map.put(4, new Student("teja", 23));

       

        for (int key : map.keySet()) {
            Student student = map.get(key);
            System.out.println("Key: " + key + ", Value: " + student.name);
        }


        for(Map.Entry<Integer,Student> entry : map.entrySet()){
            System.out.println("Key: " + entry.getKey() + ", Value: " + entry.getValue().name + ", Age: " + entry.getValue().age);
        }
    }

}
