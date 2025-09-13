public  class Animal {
    //public abstract void makeSound();

    public void goToSleep(){
        System.out.println("The animal is going to sleep.");
    }


    public Animal makeAnimal(String type){
        if(type.equals("lion")){
            return new Lion();
        }
        if(type.equals("dog")){
            return new Dog();
        }
        return null;
    }
}
