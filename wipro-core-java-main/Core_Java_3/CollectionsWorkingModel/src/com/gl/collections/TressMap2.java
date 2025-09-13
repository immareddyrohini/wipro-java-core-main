package com.gl.collections;
import java.util.Map;
import java.util.TreeMap;

public class TressMap2 {


    public static void main(String[] args) {
        TreeMap<String, Student> map = new TreeMap<>();

        map.put("1", new Student("sai teja", 20));
        map.put("2", new Student("ravi", 22));
        map.put("3", new Student("sai", 21));
        map.put("4", new Student("teja", 23));
        map.put("5", new Student("john", 24));

        for (String key : map.keySet()) {
            //Student student = map.get(key);
            System.out.println("Key: " + key + ", Value: " + map.get(key).name + ", Age: " + map.get(key).age);
        }

        System.out.println("Iterating using entrySet:");

        for (Map.Entry<String, Student> entry : map.entrySet()) {
            System.out.println("Key: " + entry.getKey() + ", Value: " + entry.getValue().name + ", Age: " + entry.getValue().age);
        }


       

        System.out.println("this is to get first key: " + map.firstKey());
        System.out.println("this is to get last key: " + map.lastKey());
        System.out.println("this is to get first entry: " + map.firstEntry().getValue().name);
        System.out.println("this is to get last entry: " + map.lastEntry().getValue().name);
        System.out.println("this is to get first value: " + map.get(map.firstKey()).name);

    }
}
