/*Create a class called "Product" with String name, generic price, discount and unit. Need a function to find total */
package com.gl.example;

public class Product<T extends Number, U extends Number, V extends Number> {

    public String name;
    private T price;
    private U discount;
    private V unit;

    public void setName(String name) {
        this.name = name;
    }

    public void setDiscount(U discount){
        this.discount = discount;
    }

    public void setPrice(T price){
        this.price = price;

    }

    public void setUnit(V unit) {
        this.unit = unit;
    }



    public double calculateTotal() {
        double discountPrice = price.doubleValue() - (price.doubleValue() * discount.doubleValue() / 100);
        return discountPrice * unit.doubleValue();
    }


    public static void main(String[] args) {
        
        Product<Integer, Integer, Integer> product1 = new Product<>();
        product1.setName("apple");
        product1.setPrice(100);
        product1.setDiscount(10);
        product1.setUnit(5);

        System.out.println("total price of product :" + product1.calculateTotal());
    }


}
