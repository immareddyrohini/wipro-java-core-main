/*2. Write a code to store ages for 10 persons and print them in the descending order and also print the ages above 18 */
package com.gl.collections;
import java.util.TreeSet;

public class Ages {
    public static void main(String[] args) {
        TreeSet<Integer> ages = new TreeSet<>();

        ages.add(22);
        ages.add(18);
        ages.add(25);
        ages.add(30);
        ages.add(15);
        ages.add(40);
        ages.add(19);
        ages.add(17);
        ages.add(21);
        ages.add(16);

        System.out.println(ages.descendingSet() + " are the ages in descending order");

        System.out.println("Ages above 18: " +ages.tailSet(18));


    }

}
