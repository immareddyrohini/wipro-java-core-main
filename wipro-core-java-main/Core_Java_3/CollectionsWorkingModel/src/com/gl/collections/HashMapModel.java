package com.gl.collections;
import java.util.HashMap;

public class HashMapModel {


    public static void main(String[] args) {
        HashMap<String, Integer> map = new HashMap<>();
        map.put("sai teja", 1);
        map.put("ravi",2);
        map.put("sai",3);
        map.put("teja",4);

        System.out.println("HashMap contents: " + map);
        System.out.println("Value for key 'sai': " + map.get("sai"));
        System.out.println("Does the map contain key 'ravi'? " + map.containsKey("ravi"));
        System.out.println("Size of the map: " + map.size());
        System.out.println("keys in the map: " + map.keySet());
        System.out.println("values in the map: " + map.values());
        System.out.println("Entries in the map: " + map.entrySet());

        for(String key :map.keySet()){
            if(map.get(key) % 2 == 0) {
                System.out.println("Key: " + key + ", Value: " + map.get(key));
            }
        }
    }
}
