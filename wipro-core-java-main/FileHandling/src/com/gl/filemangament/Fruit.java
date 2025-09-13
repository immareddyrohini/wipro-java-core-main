/*Create a class called "Fruit" with the attributes name, price, unit. This class must have a function to reutnr the total (price * unit);
Create a class called "FruitStore" where we have main function to create 5 objects of Fruit inside a ArrayList. and find the store the name and total of the products in a txt file
Example:
apple - 100
bannana - 200 */
package com.gl.filemangament;

public class Fruit {

    String name;
    int price;
    int unit;

    public Fruit(String name, int price, int unit) {
        this.name = name;
        this.price = price;
        this.unit = unit;
    }

    public int getTotal(){
        return price*unit;
    }

}
