public class Product {
     
    static final String review = "outstanding";
    int price;
    String name;
    int unit;


    public void printAll(){
        System.out.println(this.name+ " " + this.unit + " " + this.price);

    }

    public Product(){
        System.out.println("this is default");
    }

    public void smallCheck(){
        int total = price * unit;
        System.out.println(total);
    }
   

      Product(double price, int unit){
        System.out.println("total price is:"+ (price * unit));

    }
    public static void main(String[] args) {
    
    Product product = new Product(250,50);
    Product product2 = new Product();
    product.price = 250;
    product.name = "mobile";
    product.unit = 50;
    product2.price = 100;
    product2.unit = 4;
    

    System.out.println(Product.review);


    product.printAll();
    product.smallCheck();
    product2.printAll();
    product2.smallCheck();



}
}


