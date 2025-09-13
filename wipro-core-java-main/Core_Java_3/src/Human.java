public class Human extends LivingBeing {
         
    int age;

    public Human( int age, String name, String color) {
        super(name, color);
        this.age = age;
    }

    public static void main(String[] args) {
        Human human = new Human(22, "alice","white");
       System.out.println( human.GetBreathCount());
    }
    
}
