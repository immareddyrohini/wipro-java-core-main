public class Lion extends Animal {

    public void makeSound(){
        System.out.println("roars");
    }
    public void goToSleep(){
        System.out.println("The lion is going to sleep.");
    }
    

    public static void main(String[] args) {
        Animal animal = new Animal();
        //lion.makeSound();
        //lion.goToSleep();

       Animal a = animal.makeAnimal("dog");
        if (a != null) {
            //a.makeSound();
            a.goToSleep();
        } else {
            System.out.println("Unknown animal type.");
        }
    }
}
